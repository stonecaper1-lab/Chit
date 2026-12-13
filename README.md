# Chit

A tiny, free and open-source, ad-free note-taking app for Android.

- No ads, no trackers, no analytics
- The only network use is an optional update check (off by default) that reads the latest GitHub release
- Your notes stay on your device and export as plain Markdown

Status: 0.9.5 (pre-release).

Built with AI assistance (Claude), then tested and published by a human.

Licence: GPL-3.0-or-later

## Project layout

```
app/src/main/java/io/github/stonecaper1lab/chit/
  ChitApp.kt, MainActivity.kt
  data/        Prefs
    db/        Room: Note, NoteDao, ChitDatabase, NoteRepository
    backup/    zip backup, one-way folder mirror
  util/        text helpers
  ui/          ChitRoot, NotesViewModel
    components/ shared widgets, AppMark
    markdown/   mini Markdown parser and renderer
    notes/      list screen
    editor/     editor screen
    settings/   settings screen
    about/      about screen
    theme/      Material 3 theme
  update/      opt-in update check and download
  widget/      quick-add home screen widget
```
