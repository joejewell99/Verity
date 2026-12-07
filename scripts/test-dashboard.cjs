// Run against the local Vite and Spring services with Playwright on NODE_PATH.
const {chromium} = require('playwright');
const assert = require('node:assert/strict');
(async () => {
  const browser = await chromium.launch({channel:'chrome'});
  try {
    const page = await browser.newPage();
    await page.goto('http://127.0.0.1:5173');
    await page.getByRole('button',{name:/Demonstrate/}).click();
    const click = async (name, heading) => {
      await page.getByRole('button',{name,exact:true}).click();
      await page.getByRole('heading',{name:heading,exact:true}).waitFor();
    };
    await click('Reset Database','Current database \u00b7 8 purchases');
    await click('Drop Database','Current database \u00b7 0 purchases');
    assert.equal(await page.locator('del').count(),8);
    await click('Reset Database','Current database \u00b7 8 purchases');
    await page.getByRole('button',{name:/Corrected implementation/}).click();
    await page.getByRole('button',{name:'Drop Database'}).click();
    await page.getByText(/Expected protective behaviour/).waitFor();
    assert.equal(await page.locator('del').count(),0);
    console.log('Purchase history, row deletion, reset and corrected view passed.');
  } finally {await browser.close();}
})().catch(e=>{console.error(e);process.exitCode=1;});
