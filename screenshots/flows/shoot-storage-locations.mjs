// Admin → Storage locations: the window that adds one, filled in (not tested and not saved: the folder does not exist here).
// Picture: admin-storage-locations.   State: 13-db-backup or later (changes nothing).
import {dialog, fill, idle, login, main, openTab, pick, press, snap} from '../lib/shot.mjs';

await main(async ({ page }) => {
  await login(page);
  await press(page, 'Admin');
  await idle(page, 800);
  await openTab(page, 'Storage locations');
  await idle(page, 800);
  await page.getByRole('button', { name: 'Add storage location', exact: true }).click();
  await idle(page, 900);
  const d = dialog(page);
  await fill(d, 'Name', 'Videos on the second disk');
  await fill(d, 'Folder on the server', '/mnt/disk2/marginalia-videos');
  await pick(d, 'Users who may use it', 'jana').catch(() => {});
  await page.keyboard.press('Escape').catch(() => {});
  await idle(page, 600);
  await snap(page, 'admin-storage-locations');
});
