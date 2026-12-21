// Admin → Agent commands: the commands of the lorebook agents, with the name generator checked for them (on a copy).
// Pictures: admin-agent-commands.
// State: 13-db-backup (a copy is discarded).
import {idle, login, main, section, sleep, snap} from '../lib/shot.mjs';

await main(async ({ page }) => {
  await login(page);

  await section(page, 'agent-commands', async () => {
    await page.getByRole('button', { name: 'Admin', exact: true }).first().click();
    await idle(page, 900);
    await page.getByRole('tab', { name: 'Agent commands', exact: true }).click();
    await idle(page, 900);
    await page.getByRole('tabpanel', { name: 'Agent commands' }).getByRole('tab', { name: 'Lorebook agents', exact: true }).click();
    await idle(page, 900);
    // the name generator is not a lorebook command: checked here, it is offered to the lorebook agents
    await page.getByRole('tabpanel', { name: 'Agent commands' }).locator('input[placeholder="Search"]').fill('name');
    await idle(page, 900);
    // the first row, Generate names (its list of categories is checked with it)
    await page.locator('vaadin-grid vaadin-checkbox').first().click();
    await idle(page, 900);
    await sleep(400);
    await snap(page, 'admin-agent-commands');
  });
});
