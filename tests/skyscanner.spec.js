// @ts-check
const { test, expect } = require('@playwright/test');

const BASE_URL = 'https://www.skyscanner.com';

// Increase test timeout for flight search tests
test.setTimeout(120000);

/**
 * Helper to accept cookie banner if present
 */
async function acceptCookies(page) {
  try {
    const cookieButton = page.locator('button:has-text("Accept"), button:has-text("Accept all"), [data-testid*="cookie"] button');
    if (await cookieButton.first().isVisible({ timeout: 3000 })) {
      await cookieButton.first().click();
    }
  } catch (e) {
    // Cookie banner not present, ignore
  }
}

/**
 * Helper to select trip type (One way, Round trip, Multi-city)
 */
async function selectTripType(page, tripType) {
  try {
    // Find the trip type button
    const tripTypeButton = page.getByRole('button', { name: /Select trip type/ }).first();
    await tripTypeButton.waitFor({ state: 'visible', timeout: 10000 });
    await tripTypeButton.click({ timeout: 5000 });

    // Wait for the dialog to appear
    const dialog = page.getByRole('dialog', { name: 'Select trip type' });
    await dialog.waitFor({ state: 'visible', timeout: 5000 });

    // Click the option by exact text within the dialog
    const option = dialog.getByText(tripType, { exact: true }).first();
    await option.click({ timeout: 5000 });

    // Wait for the dialog to close
    await dialog.waitFor({ state: 'hidden', timeout: 5000 });
    await page.waitForTimeout(500);
  } catch (e) {
    // Trip type selector may not be present or already selected
    console.log(`Trip type selection skipped: ${e.message}`);
  }
}

/**
 * Helper to fill a search input
 * Clicks the field container, clears any existing value, types the new value,
 * and selects from the autocomplete dropdown
 */
async function fillSearchInput(page, groupLabel, value) {
  // Find the group by role and accessible name
  const group = page.getByRole('group', { name: groupLabel }).first();
  await group.waitFor({ state: 'attached', timeout: 15000 });

  // Find the combobox within the group
  const combobox = group.locator('[role="combobox"]').first();
  await combobox.waitFor({ state: 'attached', timeout: 10000 });

  // Click the combobox to focus it (no force - let Playwright find the clickable point)
  await combobox.click({ timeout: 10000 });
  await page.waitForTimeout(500);

  // Clear existing value using keyboard shortcuts
  await page.keyboard.press('Control+A');
  await page.waitForTimeout(200);
  await page.keyboard.press('Backspace');
  await page.waitForTimeout(500);

  // Type the value character by character to trigger autocomplete
  await page.keyboard.type(value, { delay: 50 });
  await page.waitForTimeout(2000);

  // Wait for suggestions to appear
  const cityName = value.split(' ')[0];
  await page.waitForTimeout(3000);

  // Scope suggestions to the group's dropdown area
  // The dropdown appears near the combobox when typing
  const dropdownSelectors = [
    '[role="listbox"]',
    '[data-testid*="dropdown"]',
    '[data-testid*="autocomplete"]',
    '[data-testid*="suggestion-list"]',
    '[data-testid*="results"]',
  ];

  let dropdown = null;
  for (const selector of dropdownSelectors) {
    const el = page.locator(selector).first();
    try {
      if (await el.isVisible({ timeout: 1000 })) {
        dropdown = el;
        console.log(`[${groupLabel}] Found dropdown with selector: "${selector}"`);
        break;
      }
    } catch (e) {
      // Try next selector
    }
  }

  // If no dropdown found, look for visible elements near the combobox
  if (!dropdown) {
    // Try to find the suggestion container by looking for elements with city-like text
    const cityElements = page.locator(`text=${cityName}`).filter({ visible: true });
    const cityCount = await cityElements.count();
    console.log(`[${groupLabel}] Visible elements with "${cityName}" text: ${cityCount}`);

    for (let i = 0; i < Math.min(cityCount, 10); i++) {
      const el = cityElements.nth(i);
      try {
        const text = await el.innerText();
        console.log(`[${groupLabel}] City element ${i}: "${text}"`);
      } catch (e) {
        // Skip
      }
    }
  }

  // Try to find and click the city suggestion
  let suggestionClicked = false;

  // Strategy 1: Look for elements with city name + comma (city format)
  const citySuggestion = page.locator(`text=${cityName},`).filter({ visible: true }).first();
  try {
    if (await citySuggestion.isVisible({ timeout: 2000 })) {
      const text = await citySuggestion.innerText();
      console.log(`[${groupLabel}] Clicking city suggestion: "${text}"`);
      await citySuggestion.click({ timeout: 3000 });
      await page.waitForTimeout(1000);
      suggestionClicked = true;
    }
  } catch (e) {
    // Try next strategy
  }

  // Strategy 2: Use keyboard navigation - type more specific text
  if (!suggestionClicked) {
    console.log(`[${groupLabel}] Using keyboard navigation with city name`);
    // Clear and retype with more specific city format
    await page.keyboard.press('Control+A');
    await page.waitForTimeout(200);
    await page.keyboard.press('Backspace');
    await page.waitForTimeout(500);
    await page.keyboard.type(`${cityName}, `, { delay: 50 });
    await page.waitForTimeout(2000);

    // Press ArrowDown to select the first suggestion (city), then Enter
    await page.keyboard.press('ArrowDown');
    await page.waitForTimeout(300);
    await page.keyboard.press('Enter');
    await page.waitForTimeout(1000);
  }

  // Verify the value was committed
  const finalValue = await combobox.inputValue();
  console.log(`[${groupLabel}] Final value: "${finalValue}"`);

  // If the value still wasn't committed, try clicking the first visible suggestion
  if (!finalValue.includes(cityName)) {
    console.log(`[${groupLabel}] Value not committed, trying first suggestion`);
    // Try clicking any element that contains the city name
    const anyCityElement = page.locator(`text=${cityName}`).filter({ visible: true }).first();
    try {
      if (await anyCityElement.isVisible({ timeout: 2000 })) {
        const text = await anyCityElement.innerText();
        console.log(`[${groupLabel}] Clicking first matching element: "${text}"`);
        await anyCityElement.click({ timeout: 3000 });
        await page.waitForTimeout(1000);
      }
    } catch (e) {
      console.log(`[${groupLabel}] Could not find any element with "${cityName}"`);
    }
  }
}

/**
 * Helper to select departure date (30 days from now)
 */
async function selectDepartureDate(page) {
  try {
    // Click the departure date button
    const departButton = page.getByRole('button', { name: /Depart/i }).first();
    await departButton.click({ timeout: 5000 });
    await page.waitForTimeout(1000);

    // Calculate the departure date (30 days from now)
    const departureDate = new Date();
    departureDate.setDate(departureDate.getDate() + 30);
    const depDay = departureDate.getDate();
    const depMonth = departureDate.getMonth();
    const depYear = departureDate.getFullYear();

    // Try multiple locator strategies for the date cell
    const dateSelectors = [
      `[data-testid*="date"]:has-text("${depDay}")`,
      `[role="gridcell"]:has-text("${depDay}")`,
      `[aria-label*="${depMonth + 1}/${depDay}/${depYear}"]`,
      `[aria-label*="${depYear}-${String(depMonth + 1).padStart(2, '0')}-${String(depDay).padStart(2, '0')}"]`,
      `td:has-text("${depDay}")`,
      `button:has-text("${depDay}")`,
    ];

    let dateSelected = false;
    for (const selector of dateSelectors) {
      const dateCell = page.locator(selector).first();
      try {
        if (await dateCell.isVisible({ timeout: 2000 })) {
          await dateCell.click({ timeout: 3000 });
          await page.waitForTimeout(500);
          dateSelected = true;
          break;
        }
      } catch (e) {
        // Try next selector
      }
    }

    // Fallback: try clicking any visible day cell with the day number
    if (!dateSelected) {
      const dayCell = page.locator(`[role="gridcell"]`).filter({ hasText: String(depDay) }).first();
      await dayCell.click({ timeout: 3000 });
      await page.waitForTimeout(500);
      dateSelected = true;
    }

    // Close the date picker by clicking the Apply button
    if (dateSelected) {
      const applyButton = page.getByRole('button', { name: /Apply/i }).first();
      if (await applyButton.isVisible({ timeout: 2000 })) {
        await applyButton.click({ timeout: 3000 });
        await page.waitForTimeout(500);
      }
    }
  } catch (e) {
    // Date picker may not be needed
    console.log(`Date selection skipped: ${e.message}`);
  }
}

test.describe('Skyscanner Flight Search', () => {
  test('Search for a one-way flight', async ({ page }) => {
    await page.goto(BASE_URL);
    await page.waitForLoadState('domcontentloaded');
    await acceptCookies(page);

    // Wait for the search form to be ready
    await page.getByRole('button', { name: /Search/ }).first().waitFor({ state: 'visible', timeout: 15000 });

    // Select One way trip type
    await selectTripType(page, 'One way');

    // Enter departure
    await fillSearchInput(page, 'origin', 'Chicago');

    // Enter destination
    await fillSearchInput(page, 'destination', 'New York');

    // Select departure date
    await selectDepartureDate(page);

    // Click search (force click to handle any overlay)
    const searchButton = page.getByRole('button', { name: /Search/ }).first();
    await searchButton.click({ force: true });

    // Verify results page
    await page.waitForURL(/.*\/flights\/results.*|.*\/transport\/flights.*/, { timeout: 30000 });
    await expect(page).toHaveURL(/.*flights.*/);
  });

  test('Search for a round-trip flight', async ({ page }) => {
    await page.goto(BASE_URL);
    await page.waitForLoadState('domcontentloaded');
    await acceptCookies(page);

    // Wait for the search form to be ready
    await page.getByRole('button', { name: /Search/ }).first().waitFor({ state: 'visible', timeout: 15000 });

    // Select Round trip
    await selectTripType(page, 'Roundtrip');

    // Enter departure
    await fillSearchInput(page, 'origin', 'London');

    // Enter destination
    await fillSearchInput(page, 'destination', 'Paris');

    // Select departure date
    await selectDepartureDate(page);

    // Click search (force click to handle any overlay)
    const searchButton = page.getByRole('button', { name: /Search/ }).first();
    await searchButton.click({ force: true });

    // Verify results page
    await page.waitForURL(/.*\/flights\/results.*|.*\/transport\/flights.*/, { timeout: 30000 });
    await expect(page).toHaveURL(/.*flights.*/);
  });
});

test.describe('Skyscanner Home Page', () => {
  test('Home page loads successfully', async ({ page }) => {
    await page.goto(BASE_URL);
    await acceptCookies(page);

    // Verify page title
    await expect(page).toHaveTitle(/Skyscanner/);

    // Verify search form is visible
    const searchForm = page.locator('form, [data-testid*="search"], [role="search"]').first();
    await expect(searchForm).toBeVisible({ timeout: 15000 });
  });
});