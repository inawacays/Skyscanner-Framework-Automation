const { chromium } = require('@playwright/test');

(async () => {
  const browser = await chromium.launch({ headless: true });
  const page = await browser.newPage();
  
  await page.goto('https://www.skyscanner.com');
  await page.waitForLoadState('domcontentloaded');
  await page.waitForTimeout(10000);

  // Check for CAPTCHA
  const bodyText = await page.locator('body').innerText();
  if (bodyText.includes('robot') || bodyText.includes('person')) {
    console.log('CAPTCHA detected!');
    await browser.close();
    return;
  }

  // Find origin group
  const originGroup = page.getByRole('group', { name: 'origin' }).first();
  await originGroup.waitFor({ state: 'attached', timeout: 15000 });

  const combobox = originGroup.locator('[role="combobox"]').first();
  await combobox.waitFor({ state: 'attached', timeout: 10000 });

  // Click and type Chicago
  await combobox.click({ timeout: 10000 });
  await page.waitForTimeout(500);
  await page.keyboard.press('Control+A');
  await page.waitForTimeout(200);
  await page.keyboard.press('Backspace');
  await page.waitForTimeout(500);
  await page.keyboard.type('Chicago', { delay: 50 });
  await page.waitForTimeout(3000);

  // Dump all suggestion-related elements
  console.log('=== SUGGESTION ELEMENTS ===');
  
  // Check for elements with data-testid containing "suggestion"
  const suggestionElements = await page.locator('[data-testid*="suggestion"]').count();
  console.log('data-testid*="suggestion" count:', suggestionElements);
  
  for (let i = 0; i < suggestionElements; i++) {
    const el = page.locator('[data-testid*="suggestion"]').nth(i);
    const info = await el.evaluate(e => ({
      tag: e.tagName,
      dataTestId: e.getAttribute('data-testid'),
      text: e.textContent,
      innerText: e.innerText,
      visible: !!(e.offsetWidth || e.offsetHeight || e.getClientRects().length),
      role: e.getAttribute('role'),
      outerHTML: e.outerHTML.substring(0, 500)
    }));
    console.log(`Suggestion ${i}:`, JSON.stringify(info, null, 2));
  }

  // Check for role="option" elements
  const optionElements = await page.locator('[role="option"]').count();
  console.log('\nrole="option" count:', optionElements);
  
  for (let i = 0; i < optionElements; i++) {
    const el = page.locator('[role="option"]').nth(i);
    const info = await el.evaluate(e => ({
      tag: e.tagName,
      text: e.textContent,
      innerText: e.innerText,
      visible: !!(e.offsetWidth || e.offsetHeight || e.getClientRects().length),
      dataTestId: e.getAttribute('data-testid'),
      outerHTML: e.outerHTML.substring(0, 500)
    }));
    console.log(`Option ${i}:`, JSON.stringify(info, null, 2));
  }

  // Check for li elements
  const liElements = await page.locator('li').count();
  console.log('\nli count:', liElements);
  
  for (let i = 0; i < Math.min(liElements, 10); i++) {
    const el = page.locator('li').nth(i);
    const info = await el.evaluate(e => ({
      tag: e.tagName,
      text: e.textContent,
      innerText: e.innerText,
      visible: !!(e.offsetWidth || e.offsetHeight || e.getClientRects().length),
      dataTestId: e.getAttribute('data-testid'),
      outerHTML: e.outerHTML.substring(0, 500)
    }));
    console.log(`LI ${i}:`, JSON.stringify(info, null, 2));
  }

  // Check for any element containing "Chicago" text
  const chicagoElements = await page.locator('text=Chicago').count();
  console.log('\nElements with Chicago text:', chicagoElements);
  
  for (let i = 0; i < Math.min(chicagoElements, 10); i++) {
    const el = page.locator('text=Chicago').nth(i);
    const info = await el.evaluate(e => ({
      tag: e.tagName,
      text: e.textContent,
      innerText: e.innerText,
      visible: !!(e.offsetWidth || e.offsetHeight || e.getClientRects().length),
      dataTestId: e.getAttribute('data-testid'),
      role: e.getAttribute('role'),
      parentHTML: e.parentElement ? e.parentElement.outerHTML.substring(0, 500) : 'none'
    }));
    console.log(`Chicago element ${i}:`, JSON.stringify(info, null, 2));
  }

  await browser.close();
})();