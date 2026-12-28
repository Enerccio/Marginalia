// Storyboard: installs the plugin, one scene of the first part with the script, the cast and the clips the (fake) model wrote.
// Pictures: plugin-storyboard-script (the Script tab), plugin-storyboard-cast (Cast and look), plugin-storyboard-clips (the Clips tab with a clip open).
// State: a COPY of 13-db-backup (the plugin and the storyboard are discarded). The answers are queued in the fake model.
import {bookTab, DESKTOP, dialog, idle, llm, login, main, menuItem, openBook, openTab, pluginJar, press, sleep, snapDialog} from '../lib/shot.mjs';
import {clickCogs} from '../lib/story.mjs';

const SCRIPT = `## Setting
A reed field beside black water, at night. An enormous low moon lays a broken road of light on the water. Cold, still, no wind.

## Present
- Tomáš: a dark coat muddy to the knees, a cracked headlamp in his hand
- Mizuki: a grey jacket, a travel bag, its strap wound around her wrist

## Beats
1. [4 s] The moon hangs low over the reeds and the water below it. The road of light on the water breaks and closes again. Two small figures stand at the right edge of the field, one of them with a lamp. Nothing else moves.
   - Sound: water against the reeds
2. [3 s] Tomáš kneels in the mud with the cracked headlamp in his left hand. He holds the other hand into its light and folds one finger after the other. His lips move without a sound. The last finger stays up.
   - Tomáš: "Hands, two." (under his breath)
3. [3.5 s] Mizuki steps out of the reeds into the edge of the light. She lifts the bag so that he can see it and pulls the strap tight around her wrist. Half of her face stays dark. She waits for his answer.
   - Mizuki: "Bag is okay. I have bandage." (slowly, looking for the words)
4. [2.5 s] A small phone glows in the palm of Tomáš and lights his face from below. He looks at it and then at the water. He closes his hand and the light is gone.
   - Tomáš: "No signal." (flat)`;

const CAST = JSON.stringify({ entries: [
  { name: 'Tomáš', kind: 'CHARACTER', look: 'a lean man in his thirties with short dark hair, tired eyes and stubble, in a dark knee-length coat and hiking boots', label: 'the man in the dark coat' },
  { name: 'Mizuki', kind: 'CHARACTER', look: 'a small Japanese woman in her late twenties with black shoulder-length hair, in a light grey rain jacket and jeans', label: 'the woman in the grey jacket' },
  { name: 'Reed field', kind: 'PLACE', look: 'a wide field of tall pale reeds in shallow mud at the edge of a lake of black water, without a building in sight', label: 'the reeds by the water' },
] });

const clip = (beat, title, seconds, shot, camera, action, characters, dialogue, sound, prompt, endState, more = {}) => ({ title, beat, seconds, shot, camera, action,
  light: 'cold moonlight, one small lamp', characters, place: 'Reed field', lookNotes: '', dialogue, sound, continues: false, endState, prompt, negativePrompt: 'text, watermark', ...more });
const CLIPS = JSON.stringify({ clips: [
  clip(1, 'The moon over the reeds', 4, 'Very wide shot, eye level', 'The camera does not move', 'The road of light on the water breaks and closes; two small figures stand at the right edge.',
    ['Tomáš', 'Mizuki'], [], 'Water against the reeds',
    'A very wide, static shot of [Reed field] at night. An enormous moon hangs low and lays a broken road of light on the water. At the right edge stand two small figures, [Tomáš] with a lamp in the hand and [Mizuki] beside him. Cold moonlight, no wind.', 'Both stand at the right edge.'),
  clip(2, 'Counting fingers', 3, 'Medium shot, low angle', 'Slow push in', 'Tomáš kneels in the mud and counts his fingers in the light of the cracked headlamp.',
    ['Tomáš'], [{ speaker: 'Tomáš', line: 'Hands, two.', delivery: 'low, under the breath' }], 'Mud, a faint buzz of the lamp',
    'A medium shot from a low angle: [Tomáš] kneels in the mud of [Reed field] with a cracked headlamp in his left hand. He holds the other hand into its light and folds one finger after the other. The camera pushes in slowly. Cold moonlight, one small warm lamp.', 'Tomáš kneels, one finger up.', { lookNotes: 'mud up to the knees, a cracked headlamp in the hand' }),
  clip(3, 'Mizuki steps out of the reeds', 3.5, 'Close-up', 'The camera does not move', 'Mizuki steps into the edge of the light and lifts the bag, the strap tight around her wrist.',
    ['Mizuki'], [{ speaker: 'Mizuki', line: 'Bag is okay. I have bandage.', delivery: 'slow, looking for the words' }], 'Reeds brushing cloth',
    'A close-up in [Reed field] at night: [Mizuki] steps out of the reeds into the edge of a lamp light and lifts a travel bag, its strap wound around her wrist. Half of her face stays dark. The camera does not move.', 'Mizuki stands with the bag raised.'),
  clip(4, 'No signal', 2.5, 'Close-up, from below', 'The camera does not move', 'A phone lights the face of Tomáš from below; he closes his hand and the light is gone.',
    ['Tomáš'], [{ speaker: 'Tomáš', line: 'No signal.', delivery: 'flat' }], 'Water',
    'A close-up from below: a small phone glows in the palm of [Tomáš] and lights his face. He looks at it, then at the water, and closes his hand; the light is gone. Dark reeds behind him, cold moonlight.', 'Tomáš in the dark, the hand closed.'),
] });

/** Nothing but the window: no spelling marks, no tooltip, not the notes button of the page behind its edge. */
async function tidy(page) {
  await page.mouse.move(960, 20);
  await page.evaluate(() => {
    document.querySelectorAll('textarea,input').forEach(e => { e.spellcheck = false; });
    document.querySelectorAll('.global-notes-fab').forEach(e => { e.style.visibility = 'hidden'; });
    document.activeElement?.blur();
  });
  await sleep(900);
}

await main(async ({ page }) => {
  await login(page);
  await page.getByRole('button', { name: 'Admin' }).click();
  await idle(page, 600);
  await openTab(page, 'Extensions');
  await idle(page, 800);
  await page.locator('vaadin-upload input[type=file]').setInputFiles(pluginJar('storyboard'));
  await idle(page, 10000);

  await openBook(page);
  await bookTab(page, 'Story');
  await clickCogs(page);
  await menuItem(page, 'Storyboard').click();
  await page.setViewportSize({ width: DESKTOP.width, height: 1200 });
  await idle(page, 1200);
  const d = dialog(page);
  await press(d, 'New scene', { wait: 900 });
  await d.getByLabel('Title', { exact: true }).first().fill('In the reeds');
  await d.getByLabel('Title', { exact: true }).first().press('Tab');
  for (const name of ['From part', 'To part']) {
    await d.getByLabel(name, { exact: true }).first().fill('1');
    await d.getByLabel(name, { exact: true }).first().press('Tab');
    await idle(page, 500);
  }
  await d.getByLabel('Description of the scene', { exact: true }).first().fill('From the moonlight on the water to "No signal". Quiet and slow, no music.');
  await d.getByLabel('Description of the scene', { exact: true }).first().press('Tab');
  await llm('/_queue', { reply: SCRIPT });
  await press(d, 'Write the script');
  await page.waitForFunction(() => [...document.querySelectorAll('vaadin-text-area')].some(a => a.value.endsWith('(flat)')), null, { timeout: 40000 });
  await sleep(2000);
  await tidy(page);
  await snapDialog(page, 'plugin-storyboard-script');

  await d.getByRole('tab', { name: 'Cast and look', exact: true }).click();
  await idle(page, 700);
  await llm('/_queue', { reply: CAST });
  await press(d, 'Draft from the scene');
  await page.waitForFunction(() => [...document.querySelectorAll('vaadin-text-area')].some(a => a.value.startsWith('a wide field of tall')), null, { timeout: 40000 });
  await sleep(1500);
  await tidy(page);
  await snapDialog(page, 'plugin-storyboard-cast');

  await d.getByRole('tab', { name: 'Clips', exact: true }).click();
  await idle(page, 700);
  await llm('/_queue', { reply: CLIPS });
  await press(d, 'Make clips');
  await d.getByText('No signal', { exact: false }).first().waitFor({ timeout: 40000 });
  await sleep(2500);
  await d.getByText('Counting fingers', { exact: false }).first().click();
  await idle(page, 1200);
  await tidy(page);
  await snapDialog(page, 'plugin-storyboard-clips');
});
