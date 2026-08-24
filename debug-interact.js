const { chromium } = require('@playwright/test');

(async () => {
  const browser = await chromium.launch({ headless: true });
  const page = await browser.newPage();
  
  await page.goto('https://www.skyscanner.com');
  await page.waitForLoadState('domcontentloaded');
  
  // Wait for the search form to load
  await page.waitForTimeout(10000);

  // Check if we hit a CAPTCHA
  const bodyText = await page.locator('body').innerText();
  if (bodyText.includes('robot') || bodyText.includes('person')) {
    console.log('CAPTCHA detected!');
    await browser.close();
    return;
  }

  console.log('Page loaded successfully');

  // Find the origin combobox
  const originGroup = page.getByRole('group', { name: 'origin' }).first();
  await originGroup.waitFor({ state: 'attached', timeout: 15000 });
  console.log('Origin group found');

  const combobox = originGroup.locator('[role="combobox"]').first();
  await combobox.waitFor({ state: 'attached', timeout: 10000 });
  console.log('Origin combobox found');

  // Click and type
  await combobox.click({ timeout: 10000, force: true });
  await page.waitForTimeout(1000);
  console.log('Clicked origin combobox');

  await combobox.type('Chicago', { delay: 100 });
  await page.waitForTimeout(3000);
  console.log('Typed Chicago');

  // Check what's in the DOM after typing
  const bodyHTML = await page.locator('body').innerHTML();
  
  // Look for suggestion-related elements
  const suggestionCount = await page.locator('[data-testid*="suggestion"]').count();
  console.log('\nSuggestion elements:', suggestionCount);

  const optionCount = await page.locator('[role="option"]').count();
  console.log('Option elements:', optionCount);

  const liCount = await page.locator('li').count();
  console.log('LI elements:', liCount);

  // Check for any element containing "Chicago"
  const chicagoElements = await page.locator('text=Chicago').count();
  console.log('Elements with Chicago text:', chicagoElements);

  for (let i = 0; i < Math.min(chicagoElements, 5); i++) {
    const el = page.locator('text=Chicago').nth(i);
    const info = await el.evaluate(e => ({
      tag: e.tagName,
      text: e.textContent,
      visible: !!(e.offsetWidth || e.offsetHeight || e.getClientRects().length),
      role: e.getAttribute('role'),
      dataTestId: e.getAttribute('data-testid'),
      parentHTML: e.parentElement ? e.parentElement.outerHTML.substring(0, 500) : 'none'
    }));
    console.log(`Chicago element ${i}:`, JSON.stringify(info, null, 2));
  }

  // Check for listbox
  const listboxCount = await page.locator('[role="listbox"]').count();
  console.log('\nListbox elements:', listboxCount);

  for (let i = 0; i < listboxCount; i++) {
    const lb = page.locator('[role="listbox"]').nth(i);
    const info = await lb.evaluate(e => ({
      visible: !!(e.offsetWidth || e.offsetHeight || e.getClientRects().length),
      innerHTML: e.innerHTML.substring(0, 1000)
    }));
    console.log(`Listbox ${i}:`, JSON.stringify(info, null, 2));
  }

  // Check for any dialog
  const dialogCount = await page.locator('[role="dialog"]').count();
  console.log('\nDialog elements:', dialogCount);

  for (let i = 0; i < dialogCount; i++) {
    const d = page.locator('[role="dialog"]').nth(i);
    const info = await d.evaluate(e => ({
      visible: !!(e.offsetWidth || e.offsetHeight || e.getClientRects().length),
      ariaLabel: e.getAttribute('aria-label'),
      innerHTML: e.innerHTML.substring(0, 1000)
    }));
    console.log(`Dialog ${i}:`, JSON.stringify(info, null, 2));
  }

  // Check the combobox value after typing
  const cbValue = await combobox.inputValue();
  console.log('\nCombobox value after typing:', cbValue);

  await browser.close();
})();