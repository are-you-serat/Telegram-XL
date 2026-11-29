# Repository guide

## Project

Telegram XL is a fork of Telegram X with restrictions removed and ghost features that violate Telegram's Terms of Service. It is unofficial and is not affiliated with Telegram.

## Scope

* Application code lives under `app/src`.
* Keep fork-specific behavior isolated and patches small so upstream changes remain easy to merge.
* Preserve the existing Telegram X architecture, naming, formatting, and localization patterns.
* Do not restore removed restrictions or disable ghost features unless the user explicitly requests it.

## Current fork behavior

* Sponsored messages are marked as viewed but are not rendered.
* Interceptable self-destruct updates are ignored for messages already loaded in the UI.
* Secret-chat screenshots are allowed and screenshot notifications are suppressed.
* Emulator detection is disabled and the client reports `is_emulator=false` to TDLib.
* Per-account ghost settings suppress typing actions, online presence, read receipts, and can force immediate offline status.

## Verification

* Run the narrowest relevant checks first.
* For Java changes, compile with `:app:compileLatestDebugJavaWithJavac` when the local Android and Rust toolchains are available.
* Never commit `local.properties`, API credentials, signing material, generated build output, or local indexing configuration.
* Keep unrelated user changes intact and group independent features into separate commits.
