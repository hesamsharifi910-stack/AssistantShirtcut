# Assistant Shortcut

A tiny Android app with exactly one job: when launched, it invokes the
phone's **default digital assistant in assistant mode** (the overlay),
then closes itself.

## Why?

On Samsung phones, double-pressing the side button can only open an app,
not the assistant overlay. Point the double-press (or a Modes and
Routines button action) at this app instead, and the double-press
effectively becomes "open my assistant" — while the long-press stays
free for the power off / restart menu.

## How it works

`MainActivity` fires an `Intent.ACTION_ASSIST` intent, which Android
routes to whichever assistant is set as the default digital assistant
app, and immediately finishes. No UI, no permissions, no data.

## Build

Push to GitHub and the included GitHub Actions workflow builds a debug
APK (JDK 17, Gradle 8.9, `gradle assembleDebug`) and uploads it as the
`AssistantShortcut-debug-apk` artifact.

Copyright © 2026 Hesam Sharifi. All rights reserved.
