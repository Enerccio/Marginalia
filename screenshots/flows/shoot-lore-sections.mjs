// The sections of a lore entry, each with its own content rating: the small edit dialog of the Lorebook tab of the story
// editor (not saved) and the full-screen lorebook editor (saved there), then the saved section in the entry's details in the
// list and in its card in the Lorebook tab.
// Pictures: lorebook-entry-sections (the dialog), lorebook-fullscreen-sections (the editor), lorebook-entry-inline-sections
// (the details), lorebook-tab-sections (the card).
// State: 13-db-backup (a copy is discarded).
import {DESKTOP, dialog, idle, login, main, openBook, bookTab, openTab, press, section, sleep, snap, snapDialog} from '../lib/shot.mjs';
import {widenSidebar} from '../lib/story.mjs';

const NAME = 'Diary';
const TEXT = 'Mizuki keeps a diary in Japanese that nobody in the valley can read. Its last pages are about Tomáš: what she '
  + 'could not tell him, and why she stays.';

/** Adds a section to the open entry inside `scope`: its name, the rating Mature and (when the content field is given) its text. */
async function addSection(page, scope, content) {
  await scope.getByRole('button', { name: 'Add section', exact: true }).click();
  await idle(page, 700);
  const name = scope.locator('input[placeholder="Section name"]');
  await name.fill(NAME);
  await name.press('Enter');
  await idle(page, 500);
  // the rating of the section: the combo box beside the name, in the same row
  const rating = name.locator('xpath=ancestor::vaadin-text-field[1]/following-sibling::vaadin-combo-box[1]').locator('input');
  await rating.click();
  await rating.fill('Mature');
  await page.getByRole('option', { name: 'Mature', exact: true }).first().click().catch(() => rating.press('Enter'));
  await idle(page, 500);
  if (content) {
    await content.click();
    await content.fill(TEXT);
    await content.press('Tab');
    await idle(page, 500);
  }
}

await main(async ({ page }) => {
  await login(page);

  await section(page, 'entry-dialog', async () => {
    await openBook(page);
    await bookTab(page, 'Story');
    await widenSidebar(page, 700);
    // the second tab of that name: the first is the Lorebook tab of the book window
    await page.getByRole('tab', { name: 'Lorebook', exact: true }).nth(1).click();
    await idle(page, 900);
    await page.locator('vaadin-grid-cell-content').filter({ hasText: 'Mizuki Hayashida' })
      .locator('vaadin-button[title="Edit entry"]').first().click();
    await idle(page, 1000);
    const d = dialog(page);
    await addSection(page, d, d.getByLabel('Content', { exact: true }).and(d.locator('textarea')).first());
    // a taller window: the whole dialog without scrolling
    await page.setViewportSize({ width: DESKTOP.width, height: 1200 });
    await idle(page, 800);
    await snapDialog(page, 'lorebook-entry-sections');
    await page.setViewportSize(DESKTOP);
    await idle(page, 500);
    await press(d, 'Cancel', { wait: 600 });
  });

  await section(page, 'fullscreen', async () => {
    await page.getByRole('button', { name: 'Exit', exact: true }).last().click();
    await idle(page, 1000);
    await openTab(page, 'Lorebooks');
    await idle(page, 900);
    await page.getByRole('button', { name: 'Full-screen editor', exact: true }).click();
    await idle(page, 1500);
    const d = dialog(page);
    await page.getByRole('button', { name: 'Open in new tab' }).nth(3).click();        // Mizuki Hayashida
    await idle(page, 1500);
    await addSection(page, d, null);
    // the text of the new section, in the editor of the content (a text area while it is edited)
    const content = d.locator('textarea:visible').last();
    await content.click();
    await content.fill(TEXT);
    await idle(page, 900);
    await snap(page, 'lorebook-fullscreen-sections');
    await press(d, 'Close', { wait: 900 });
  });

  // the full-screen editor saved the section: the details of the entry in the list show it too
  await section(page, 'inline', async () => {
    const at = await page.evaluate(() => {
      const inp = [...document.querySelectorAll('vaadin-text-field')].find(f => f.value === 'Mizuki Hayashida');
      if (!inp) return null;
      const r = inp.getBoundingClientRect();
      const y = r.y + r.height / 2;
      const b = [...document.querySelectorAll('vaadin-button')].find(b => {
        const br = b.getBoundingClientRect();
        return Math.abs(br.y + br.height / 2 - y) < 12 && b.querySelector('[icon="fas:angle-down"]');
      });
      if (!b) return null;
      const br = b.getBoundingClientRect();
      return { x: br.x + br.width / 2, y: br.y + br.height / 2 };
    });
    if (at == null) throw new Error('entry row not found');
    await page.mouse.click(at.x, at.y);
    await idle(page, 1200);
    await page.getByRole('tab', { name: /^Diary/ }).first().click();
    await idle(page, 800);
    await snap(page, 'lorebook-entry-inline-sections');
  });

  // and the Lorebook tab of the story editor lists them under their names
  await section(page, 'story-tab', async () => {
    await openBook(page);
    await bookTab(page, 'Story');
    await widenSidebar(page, 700);
    await page.getByRole('tab', { name: 'Lorebook', exact: true }).nth(1).click();
    await idle(page, 900);
    await page.locator('vaadin-grid-cell-content').filter({ hasText: 'Mizuki Hayashida' }).first().click();
    await idle(page, 1200);
    await snap(page, 'lorebook-tab-sections');
  });
});
