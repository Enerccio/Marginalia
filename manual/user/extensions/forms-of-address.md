---
label: Forms of Address
order: 33
---

# Forms of Address

What the characters of a book call each other: first name, last name, a nickname, *Professor*, *Sensei*, *-san*. You fill it in
once, for every pair of characters, and the model gets it with every generation, so a character does not say *Tom* in one chapter
and *Mr Hale* in the next.

## The Forms of Address tab

The left sidebar of the [story editor](../books/story-editor.md) gets a **Forms of Address** tab next to *Outline*. Changes are
saved to the book as you make them and used by the next generation.

![The Forms of Address tab](../../images/plugin-formsofaddress.png)

1. Add the characters: **Import characters** offers those of the [Character Tracker](character-tracker.md) and the entries of the
   [lorebooks](../lorebooks/index.md) of the book, you check the ones you want. **Add character** adds one by its name.
2. Fill in the matrix. A **row** is the character who speaks, a **column** the one who is spoken to, so the two directions of a
   pair are two fields: Mizuki says *Hájek-san*, Tomáš says *Mizuki*.

Write into a field what the speaker says. Several forms are separated with commas, and you can add when each is used:
`Captain, in private Rin`. While you type, the field offers what the others call that character and the parts of the name. Leave a
field empty when it does not matter: only the filled fields are sent to the model.

A click on a name renames the character (the forms stay) or deletes it with all its forms.

!!!
A double click on the tab shows it alone in the whole editor, which helps with a large cast. Another double click brings the story back.
!!!

## Importing characters

![Importing characters](../../images/plugin-formsofaddress-import.png)

A lorebook also has places and things, so nothing is checked at first; the tooltip of a name shows the text of its entry. The
import copies only the names. Characters that are in the matrix already are not offered, so you can import again when the book gets
new ones.

## Where it goes in the prompt

| Field | |
|---|---|
| **Insert into prompt** | Turns the insertion on or off without deleting the forms. |
| **Insertion depth** | Where the forms go, counted in messages from the end of the prompt: `0` - after the instructions of the turn (the very last message), `1` - right before them, `2` - before the last story part, and so on. A large depth puts them right after the system prompt. |
| **Role** | Whether they are sent as a *System*, *User* or *Assistant* message. |

Below the fields is an estimate of the size in tokens, which are taken from the room for the story. All the filled pairs are sent,
so a large matrix takes more.

## The forms as a macro

Instead of the automatic insertion, you can place the forms yourself with a [macro](../templates/macros.md#commands), in the master
template, the user prompt or a lorebook entry:

| Macro | Result |
|---|---|
| {%{`{{command::forms-of-address}}`}%} | The forms of all characters. |
| {%{`{{command::forms-of-address::{{presentCharacters}}}}`}%} | Only those between the **Present Characters** of the turn. You can also write names, separated by commas. |

A part of a name is enough: *Rin* finds *Rin Kobayashi*. The macro works whether or not **Insert into prompt** is on, so switch
that off when you use the macro, or the model gets the forms twice.

[Agents](../agents.md) can read the forms with the same command, `forms-of-address`.

## Storage

The forms are stored with the book, so they are part of [book backups](../books/backups.md) and copies.
