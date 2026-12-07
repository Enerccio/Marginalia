// Reviewer: the review of the last part written as a forum thread (View / Generate Thread, 1.11.0).
// Picture: plugin-reviewer-thread (the thread: the post and nested comments, written by the fake model as JSON, rules review-thread*).
// State: a COPY of 21-chaptermarker (the thread is kept with the part), discarded. The fake model must run.
import {bookTab, closeDialog, idle, login, main, openBook, section, sleep, snapDialog} from '../lib/shot.mjs';
import {parts} from '../lib/story.mjs';

const reviewMenu = async (page, item) => {
  const last = parts(page).last();
  await last.scrollIntoViewIfNeeded();
  await last.locator('.chat-message-content > vaadin-horizontal-layout > vaadin-horizontal-layout > vaadin-button.margin-left-auto').first().click();
  await idle(page, 400);
  await page.locator('[role=menuitem]').filter({ hasText: /^\s*Review\s*$/ }).first().click();      // a sub menu of the part menu (opens on click)
  await sleep(500);
  await page.getByRole('menuitem', { name: item, exact: false }).first().click();
};

await main(async ({ page }) => {
  await login(page);
  await openBook(page);
  await bookTab(page, 'Story');

  await section(page, 'thread', async () => {
    await reviewMenu(page, 'View / Generate Thread');
    await page.getByText('Keep the Japanese in romaji', { exact: false }).first().waitFor({ timeout: 60000 });
    await page.getByRole('button', { name: 'Stop generating' }).waitFor({ state: 'detached', timeout: 30000 }).catch(() => {});
    await sleep(1000);
    await snapDialog(page, 'plugin-reviewer-thread');
    await closeDialog(page);
  });
});
