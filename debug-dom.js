const { chromium } = require('@playwright/test');

(async () => {
  const browser = await chromium.launch({ headless: true });
  const page = await browser.newPage();
  
  await page.goto('https://www.skyscanner.com');
  await page.waitForLoadState('domcontentloaded');
  
  // Wait for the search form to load
  await page.waitForTimeout(10000);

  // Check what's on the page
  const bodyText = await page.locator('body').innerText();
  console.log('Page text (first 500 chars):', bodyText.substring(0, 500));

  // Check for comboboxes
  const comboboxes = await page.locator('[role="combobox"]').count();
  console.log('\nNumber of comboboxes:', comboboxes);

  for (let i = 0; i < comboboxes; i++) {
    const cb = page.locator('[role="combobox"]').nth(i);
    const info = await cb.evaluate(el => ({
      tag: el.tagName,
      role: el.getAttribute('role'),
      ariaLabel: el.getAttribute('aria-label'),
      value: el.value || el.textContent,
      visible: !!(el.offsetWidth || el.offsetHeight || el.getClientRects().length),
      parentHTML: el.parentElement ? el.parentElement.outerHTML.substring(0, 300) : 'none'
    }));
    console.log(`Combobox ${i}:`, JSON.stringify(info, null, 2));
  }

  // Check for group elements
  const groups = await page.locator('[role="group"]').count();
  console.log('\nNumber of groups:', groups);

  for (let i = 0; i < groups; i++) {
    const g = page.locator('[role="group"]').nth(i);
    const info = await g.evaluate(el => ({
      ariaLabel: el.getAttribute('aria-label'),
      visible: !!(el.offsetWidth || el.offsetHeight || el.getClientRects().length),
      innerHTML: el.innerHTML.substring(0, 300)
    }));
    console.log(`Group ${i}:`, JSON.stringify(info, null, 2));
  }

  // Check for trip type button
  const tripTypeButtons = await page.locator('button:has-text("Select trip type")').count();
  console.log('\nTrip type buttons:', tripTypeButtons);
  for (let i = 0; i < tripTypeButtons; i++) {
    const btn = page.locator('button:has-text("Select trip type")').nth(i);
    const info = await btn.evaluate(el => ({
      text: el.textContent,
      visible: !!(el.offsetWidth || el.offsetHeight || el.getClientRects().length),
      outerHTML: el.outerHTML.substring(0, 300)
    }));
    console.log(`Trip type button ${i}:`, JSON.stringify(info, null, 2));
  }

  // Check for "From" text
  const fromTexts = await page.locator('text=From').count();
  console.log('\n"From" text elements:', fromTexts);
  for (let i = 0; i < fromTexts; i++) {
    const ft = page.locator('text=From').nth(i);
    const info = await ft.evaluate(el => ({
      text: el.textContent,
      visible: !!(el.offsetWidth || el.offsetHeight || el.getClientRects().length),
      tag: el.tagName,
      parentHTML: el.parentElement ? el.parentElement.outerHTML.substring(0, 300) : 'none'
    }));
    console.log(`"From" text ${i}:`, JSON.stringify(info, null, 2));
  }

  // Check for input elements
  const inputs = await page.locator('input').count();
  console.log('\nNumber of inputs:', inputs);
  for (let i = 0; i < inputs; i++) {
    const inp = page.locator('input').nth(i);
    const info = await inp.evaluate(el => ({
      type: el.type,
      placeholder: el.placeholder,
      ariaLabel: el.getAttribute('aria-label'),
      value: el.value,
      visible: !!(el.offsetWidth || el.offsetHeight || el.getClientRects().length),
      parentHTML: el.parentElement ? el.parentElement.outerHTML.substring(0, 300) : 'none'
    }));
    console.log(`Input ${i}:`, JSON.stringify(info, null, 2));
  }

  await browser.close();
})();