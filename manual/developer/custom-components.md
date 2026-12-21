---
label: Custom components
order: 905
covers:
  - marginalia/src/main/java/com/github/enerccio/marginalia/ui/dialogs/manuscript/ManuscriptTreePart.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/ui/dialogs/TokenUsageDialog.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/ui/dialogs/agent/AgentContextView.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/ui/components/LorebookEntryEditor.java
  - marginalia/src/main/frontend
verified: e0da0ccf9
---

# Custom components

The four components that wrap a JavaScript library (`TreantTree`, `ChartJs`, `GraphView`, `MarkdownEditor`), how they reach the
browser, how to add another one and what a plugin may do with them are described in the documentation of LLM Vaadin Commons,
**[Custom components](https://enerccio.github.io/llm-vaadin-commons/custom-components/)**. Marginalia uses them here:

| Component | Used for |
|---|---|
| [`TreantTree`](https://enerccio.github.io/llm-vaadin-commons/custom-components/#treanttree) | The story tree (`ManuscriptTreePart`, `PhoneManuscriptTreePart`). |
| [`ChartJs`](https://enerccio.github.io/llm-vaadin-commons/custom-components/#chartjs) | `TokenUsageDialog` (doughnut and bar charts) and `AgentContextView` (the three charts of the Context tab of an agent's console). |
| [`GraphView`](https://enerccio.github.io/llm-vaadin-commons/custom-components/#graphview) | The *Character Tracker* plugin (relationship map). |
| [`MarkdownEditor`](https://enerccio.github.io/llm-vaadin-commons/custom-components/#markdowneditor) | The content of an entry in the full-screen lorebook editor (`LorebookEntryEditor`: the text of the section open in its `LoreSectionsBar`; the links to lore entries are `LoreMentions`). |

A component only Marginalia uses keeps its script in `marginalia/src/main/frontend`; one that belongs to no story concept goes into
the platform. Note a new one in [Project structure](project-structure.md) too.

Of the Vaadin add-ons, Marginalia uses Viritin's `VTabSheet` for the tab sheet of the book window (the left bar of the story editor,
which extensions add tabs to, is the `TabDock` widget) and the Font Awesome iconset for the buttons.
