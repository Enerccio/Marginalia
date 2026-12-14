// Lore Updater: a reading of the story by the (fake) model, its review, the Lore updates tab with the versions, the difference
// from the entry's own text, and the book's Lore tab that shows the book's version. Pictures: plugin-loreupdater-review,
// plugin-loreupdater, plugin-loreupdater-diff, plugin-loreupdater-lore-tab.
// State: 21-chaptermarker (or any step with the story and its lore usage) with
// marginalia/plugins/lore-updater/target/lore-updater-<version>.jar copied into the extensions folder of the data folder (the
// steps hold no lore-updater JAR), and the fake model running (bin/start-llm.sh). The ids of the entries in the request depend
// on the lore the generations used: a first reading with an empty answer shows them (the request in the log of the fake model),
// the reading is set back to the start and the real answer is queued with those ids.
import {bookTab, dialog, dialogBox, idle, llm, login, main, openBook, snap} from '../lib/shot.mjs';
import {sideTab, widenSidebar} from '../lib/story.mjs';

const TOMAS = 'Tomáš Hájek';
const CELLAR = 'Prague Cellar';

/** The text of an entry in the last reading request, by its name; the id with it. */
function entryOf(user, name) {
  const re = /<entry id="(e\d+)" name="([^"]*)">\n([\s\S]*?)\n<\/entry>/g;
  for (const m of user.matchAll(re)) {
    if (m[2] === name) return { id: m[1], text: m[3] };
  }
  return null;
}

await main(async ({ page }) => {
  await llm('/_reset', {});
  await login(page);
  await openBook(page);
  await bookTab(page, 'Story');
  await widenSidebar(page, 700);
  await sideTab(page, 'Lore updates');

  // the first reading: nothing changes, the request shows the ids
  await llm('/_queue', { reply: JSON.stringify({ updates: [] }) });
  await page.getByRole('button', { name: 'Read the story' }).click();
  await page.getByText(/^Read (\d+) of \1 parts$/).first().waitFor({ timeout: 60000 }).catch(() => {});
  await idle(page, 800);
  const request = (await llm('/_log')).filter(r => r.messages[0].content.startsWith('You keep the lore entries')).pop();
  if (!request) throw new Error('no reading request in the log of the fake model');
  const user = request.messages.at(-1).content;
  const tomas = entryOf(user, TOMAS);
  const cellar = entryOf(user, CELLAR);
  if (!tomas || !cellar) throw new Error('the reading did not send the entries: ' + [...user.matchAll(/name="([^"]*)"/g)].map(m => m[1]).join(', '));

  // back to the start, and the real reading (the mouse off the tooltip of the button)
  await page.mouse.move(600, 700);
  await idle(page, 300);
  await page.locator('vaadin-details-summary').filter({ hasText: /^\s*Settings\s*$/ }).click();
  await idle(page, 400);
  await page.getByRole('button', { name: 'Read from the start' }).click();
  await idle(page, 400);
  await dialog(page).getByRole('button', { name: 'Yes', exact: true }).click();
  await idle(page, 600);
  await page.locator('vaadin-details-summary').filter({ hasText: /^\s*Settings\s*$/ }).click();
  await idle(page, 400);

  const tomasText = tomas.text.replace(
    'Hid his Japanese because it embarrasses him;',
    'Hid his Japanese because it embarrasses him, until he answered Mizuki in it in the reed fields; now they speak it when they are alone;');
  const cellarText = cellar.text.replace(
    'one wall holds a bricked archway the tour never mentions.',
    'one wall holds a bricked archway the tour never mentions. The archway is a door: Tomáš and Mizuki went through it into the valley of the Lyrasil.');
  await llm('/_queue', { reply: JSON.stringify({ updates: [
    { entry: cellar.id, part: 2, reason: 'The archway took Tomáš and Mizuki into the valley.', text: cellarText },
    { entry: tomas.id, part: 4, reason: 'Mizuki has heard him speak Japanese.', text: tomasText },
  ] }) });
  await page.getByRole('button', { name: 'Read the story' }).click();
  await page.getByText('New versions of the lore').first().waitFor({ timeout: 60000 });
  await idle(page, 800);
  await snap(page, 'plugin-loreupdater-review', { locator: dialogBox(page), pad: 6 });
  await dialog(page).getByRole('button', { name: 'Apply', exact: true }).click();
  await idle(page, 1000);

  // the tab with the versions of Tomáš
  await page.locator('vaadin-details-summary').filter({ hasText: TOMAS }).first().click();
  await idle(page, 600);
  await snap(page, 'plugin-loreupdater');

  await page.getByRole('button', { name: "Difference from the entry's own text" }).first().click();
  await idle(page, 800);
  await snap(page, 'plugin-loreupdater-diff', { locator: dialogBox(page), pad: 6 });
  await dialog(page).getByRole('button', { name: 'Close', exact: true }).click();
  await idle(page, 500);

  // the book's Lore tab: the entry shows the book's version, with the bar above its text
  await bookTab(page, 'Lorebook');
  const y = await page.evaluate(name => {
    const f = [...document.querySelectorAll('vaadin-text-field')].find(x => x.value === name);
    f.scrollIntoView({ block: 'center' });
    const r = f.getBoundingClientRect(); return r.y + r.height / 2;
  }, TOMAS);
  // the row's buttons: the details, the full screen editor, delete; the one before the full screen editor opens the details
  const toggle = await page.evaluate(y => {
    const buttons = [...document.querySelectorAll('vaadin-grid-cell-content vaadin-button')]
      .map(b => ({ b, r: b.getBoundingClientRect() })).filter(x => Math.abs(x.r.y + x.r.height / 2 - y) < 12 && x.b.closest('vaadin-horizontal-layout'))
      .sort((a, c) => a.r.x - c.r.x);
    const full = buttons.findIndex(x => /full.screen/i.test(x.b.getAttribute('aria-label') || ''));
    const t = buttons[full - 1].r; return { x: t.x + t.width / 2, y: t.y + t.height / 2 };
  }, y);
  await page.mouse.click(toggle.x, toggle.y);
  await idle(page, 1200);
  await page.evaluate(name => { const f = [...document.querySelectorAll('vaadin-text-field')].find(x => x.value === name); f.scrollIntoView({ block: 'start' }); }, TOMAS);
  await idle(page, 600);
  await page.getByText('This book has its own version of the entry', { exact: false }).first().waitFor({ timeout: 10000 });
  await snap(page, 'plugin-loreupdater-lore-tab');
});
