// Forms of Address: installs the plugin, imports the cast from the Character Tracker and fills in the matrix.
// Pictures: plugin-formsofaddress (the tab), plugin-formsofaddress-import (the import dialog).
// State: a COPY of 14-characters (the plugin and the matrix are discarded).
import {bookTab, dialog, idle, login, main, openBook, openTab, pluginJar, press, snap, snapDialog} from '../lib/shot.mjs';
import {sideTab, widenSidebar} from '../lib/story.mjs';

const FORMS = {
  'Tomáš Hájek': { 'Mizuki Hayashida': 'Mizuki, Mizuki-san', Saellen: 'Saellen', Steing: 'sir' },
  'Mizuki Hayashida': { 'Tomáš Hájek': 'Hájek-san', Saellen: 'Saellen-san', Steing: 'Steing-san' },
  Saellen: { 'Tomáš Hájek': 'lad, reed-boy', 'Mizuki Hayashida': 'girl, little nurse', Steing: 'Assessor' },
  Steing: { 'Tomáš Hájek': 'you there', 'Mizuki Hayashida': 'the woman', Saellen: 'ferry-woman' },
};

/** Checks the row of the grid that has the name: the cells of a row are siblings in the page, so it is found by its height. */
async function checkRow(page, name) {
  const y = (await dialog(page).locator('vaadin-grid-cell-content').filter({ hasText: name }).first().boundingBox()).y;
  for (const box of await dialog(page).locator('vaadin-grid-cell-content vaadin-checkbox').all()) {
    const at = await box.boundingBox();
    if (at && Math.abs(at.y - y) < 20) {
      await box.click();
      return;
    }
  }
  throw new Error('no row ' + name);
}

await main(async ({ page }) => {
  await login(page);
  await page.getByRole('button', { name: 'Admin' }).click();
  await idle(page, 600);
  await openTab(page, 'Extensions');
  await idle(page, 800);
  await page.locator('vaadin-upload input[type=file]').setInputFiles(pluginJar('forms-of-address'));
  await idle(page, 10000);

  await openBook(page);
  await bookTab(page, 'Story');
  await widenSidebar(page, 920);
  await sideTab(page, 'Forms of Address');
  await press(page, 'Import characters');
  await idle(page, 800);
  const d = dialog(page);
  for (const name of Object.keys(FORMS)) {
    await checkRow(page, name);
  }
  await idle(page, 400);
  await snapDialog(page, 'plugin-formsofaddress-import');
  await press(d, 'Import (4)');
  await idle(page, 800);

  for (const [speaker, row] of Object.entries(FORMS)) {
    for (const [addressed, form] of Object.entries(row)) {
      const input = page.getByLabel(`How ${speaker} addresses ${addressed}`, { exact: true });
      await input.fill(form);
      await input.press('Tab');
      await idle(page, 150);
    }
  }
  await idle(page, 600);
  await page.evaluate(() => document.activeElement && document.activeElement.blur());
  await page.locator('.forms-of-address-matrix').evaluate(e => { e.scrollLeft = 0; });
  await snap(page, 'plugin-formsofaddress');
});
