// The short version of a lore entry: in the details of the entry in the lorebook list (written, then the content changed, so the note
// shows), the window in which a model writes it, and the activation preview with the entry sent in short.
// Pictures: lorebook-short-version, lorebook-short-version-dialog, lorebook-short-version-preview.
// State: a COPY of 13-db-backup (the entry is changed, the data is discarded).
import {DESKTOP, dialog, idle, llm, login, main, openTab, press, section, sleep, snap, snapDialog} from '../lib/shot.mjs';

const TEXT = 'Mizuki Hayashida, 27, a Japanese nurse on her first trip abroad, travels with Tomáš. Alive. The full entry has her character, how she speaks and her family.';
const DRAFT = 'Mizuki Hayashida is a nurse from Sendai who came through with Tomáš; she is alive and speaks only broken English with strangers. '
  + 'The full entry has her manner, her habits and her family.';

await main(async ({ page }) => {
  await login(page);
  await openTab(page, 'Lorebooks');
  await idle(page, 900);
  const at = await page.evaluate(() => {
    const r = [...document.querySelectorAll('vaadin-text-field')].find(f => f.value === 'Mizuki Hayashida').getBoundingClientRect();
    const y = r.y + r.height / 2;
    const b = [...document.querySelectorAll('vaadin-button')].find(b => {
      const q = b.getBoundingClientRect();
      return Math.abs(q.y + q.height / 2 - y) < 12 && b.querySelector('[icon="fas:angle-down"]');
    }).getBoundingClientRect();
    return { x: b.x + b.width / 2, y: b.y + b.height / 2 };
  });
  await page.mouse.click(at.x, at.y);
  await idle(page, 1200);

  await section(page, 'details', async () => {
    await page.getByRole('checkbox', { name: 'Short version', exact: true }).first().click();
    await idle(page, 900);
    const areas = page.locator('vaadin-text-area:visible textarea');
    await areas.nth(1).fill(TEXT);
    await areas.nth(1).press('Tab');
    await idle(page, 1200);
    await areas.first().fill((await areas.first().inputValue()) + ' Afraid of deep water.');
    await areas.first().press('Tab');
    await idle(page, 1500);
    await page.setViewportSize({ width: DESKTOP.width, height: 1200 });
    await idle(page, 800);
    await page.mouse.move(5, 5);
    await page.evaluate(() => { document.querySelectorAll('textarea').forEach(e => { e.spellcheck = false; }); document.activeElement?.blur(); });
    await sleep(500);
    await snap(page, 'lorebook-short-version');
    await page.setViewportSize(DESKTOP);
    await idle(page, 500);
  });

  await section(page, 'dialog', async () => {
    await page.getByRole('button', { name: 'Write with the model', exact: true }).first().click();
    await idle(page, 1000);
    const d = dialog(page);
    await llm('/_queue', { reply: DRAFT });
    await d.getByRole('button', { name: 'Write with the model', exact: true }).click();
    await page.waitForFunction(t => [...document.querySelectorAll('vaadin-text-area')].some(a => a.value.endsWith(t)), 'her family.', { timeout: 30000 });
    await sleep(1200);
    await d.locator('textarea').first().evaluate(e => { e.spellcheck = false; e.blur(); });
    await snapDialog(page, 'lorebook-short-version-dialog');
    await press(d, 'Close', { wait: 700 });
  });

  await section(page, 'preview', async () => {
    await page.setViewportSize({ width: DESKTOP.width, height: 1200 });
    await page.getByRole('button', { name: 'Preview activation', exact: true }).first().click();
    await idle(page, 1000);
    await dialog(page).locator('textarea').first().fill('A quiet morning at the river. Tomáš washes his face and counts what is left in the bag.');
    await idle(page, 1800);
    await snapDialog(page, 'lorebook-short-version-preview');
  });
});
