# Forms of Address

What the characters of a book call each other (first name, last name, nicknames, *Professor*, *Sensei*, *-san*), as a matrix the
author fills in and the model gets with every generation.

![The Forms of Address tab](../../../manual/images/plugin-formsofaddress.png)

## Usage

The story view gets a *Forms of Address* tab in its left sidebar:

- *Import characters* - the characters of the Character Tracker and the entries of the lorebooks of the book, to choose from;
  *Add character* adds one by its name,
- the matrix - a row speaks, a column is spoken to; several forms are separated with commas, an empty field is not sent. A click on
  a name renames or deletes the character,
- *Insert into prompt*, *Insertion depth* (the number of prompt messages after the forms) and *Role*, as in the Author's Note.

## As a macro

`{{command::forms-of-address}}` gives the forms of all characters, `{{command::forms-of-address::{{presentCharacters}}}}` only those
between the characters of the list. It works whether or not *Insert into prompt* is on. Agents can use the command too.

## How it works

In `BEFORE_PREPARE_CONTENT` the plugin builds the text (`AddressText`) and reserves its tokens, in `AFTER_PREPARE_PAYLOAD` it inserts
it into the payload. The characters of the Character Tracker are read from the attributes of the book (`story-tracker-common`, embedded),
so that plugin need not be installed.

## Storage

In the attributes of the book under `com.github.enerccio.marginalia.extensions.formsofaddress`: the settings, the characters (an id and a
name) and the forms by the ids of the speaker and the one spoken to. Included in backups and copies of the book.
