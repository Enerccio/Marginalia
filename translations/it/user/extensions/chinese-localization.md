---
label: Localizzazione cinese
order: 18
---

# Localizzazione cinese

Aggiunge il cinese semplificato (中文（简体）) alle lingue dell'interfaccia utente.

Il cinese è composto da due estensioni: **chinese-localization** (la lingua e i testi dell'accesso, degli utenti, dei modelli,
delle impostazioni e dell'amministrazione) e **chineselocalization** (il resto di Marginalia e i suoi prompt integrati).
Un amministratore le carica entrambe.

<a id="using-it"></a>

## Come si usa

Dopo che un amministratore ha caricato le estensioni ([Gestire le estensioni](../administration/extensions.md)), *中文（简体）*
si trova nel selettore **Lingua** in fondo allo spazio di lavoro (nel menu su un [telefono](../phone.md)), accanto a
inglese e giapponese. Sceglilo e la pagina si ricarica in cinese; la scelta viene salvata nel tuo account, quindi vale su
ogni dispositivo da cui accedi. Ogni utente sceglie la propria lingua.

![L'editor delle storie in cinese](../../images/plugin-chineselocalization.png)

L'interfaccia è tradotta: menu, pulsanti, messaggi, descrizioni delle variabili e delle macro dei template. Un testo che
non ha ancora una traduzione cinese viene mostrato in inglese.

La seconda estensione aggiunge inoltre il cinese alla **Lingua dei prompt** delle impostazioni (*Impostazioni → Template*, vedi
[Lingua dei prompt](../account.md#prompt-language)): i prompt integrati dell'applicazione e dei plugin vengono allora
inviati in cinese. È una scelta a sé, indipendente dalla lingua dell'interfaccia. I tuoi libri, i lorebook e i
prompt che hai scritto tu non vengono modificati.

<a id="removing-it"></a>

## Rimozione

Scaricando chinese-localization si toglie la lingua dell'interfaccia; scaricando chineselocalization si tolgono i
prompt cinesi e i testi propri di Marginalia vengono mostrati in inglese. Gli utenti che l'avevano scelto vedono, e
inviano, in inglese finché non scelgono un'altra lingua; la loro scelta viene conservata e torna valida quando l'estensione viene caricata.

<a id="for-developers"></a>

## Per gli sviluppatori

Le estensioni sono l'esempio per aggiungere una lingua: vedi
[Plugin di esempio → Localizzazione cinese](../../developer/plugins/example.md#walkthrough-chinese-localization).
