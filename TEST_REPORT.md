# Test report

## Summary

- Clean build: PASS. Built from a fresh local clone with Gradle 9.5.1 and JDK 26.
- Dedicated server startup: PASS. Minecraft 26.2 / Fabric Loader 0.20.1 loaded `attr43diag 1.0.0` and reached `Done` on `127.0.0.1:25605`.
- Real client: UNTESTED. A client is not required for this logging-only behavior; user-reported tests do not identify this diagnostic or a client version.
- Server-side output: PASS. The run printed `ATTR 0 minecraft:air_drag_modifier` through `ATTR 39 minecraft:waypoint_receive_range`.
- No exception or mod-specific startup error was observed. The server was stopped after the startup evidence was collected.

## Publish-only tasks

| Task | Status | Evidence |
|---|---|---|
| T1: actual behavior | PASS | The initializer registers a `SERVER_STARTED` callback. It iterates `BuiltInRegistries.ATTRIBUTE` and logs each numeric registry ID and namespaced key. It registers nothing. It changes no gameplay state. It does not create files or send mod-specific network data. |
| T2: environment | PASS | `fabric.mod.json` declares `environment: server`; the isolated dedicated server loaded the mod. |
| T3: similar project/origin | PASS | No exact project with this name or matching diagnostic purpose was found in public search or the user's GitHub repositories. The project is a local diagnostic and has no upstream dependency or copied code/assets. Fabric's registry documentation describes registry identifiers and numeric IDs: https://wiki.fabricmc.net/tutorial:registry |
| T4: real logs/crashes in samples | PASS | No test/sample log, crash report, or diagnostic output file exists in the source project. The only registry output came from the isolated test server and is excluded from the clean repository. |
| T5: data behavior | PASS | Reads the in-memory built-in attribute registry after server startup; writes IDs and names to the ordinary Minecraft server log; reads/writes no other data; sends no network payload. |

## License and redaction

Source and metadata declare MIT; no third-party code or assets are included. The clean repository and built jar contain no base mod jars, server logs, worlds, player data, tokens, personal email, or local home path. A local identifier scan found only the intentionally required public GitHub account in `LISTING.md`'s source link and the requested GitHub `noreply` author metadata in commit history. No accidental personal-data hits remain.

## Manual review steps

1. On a disposable Minecraft 26.2 dedicated server with Fabric Loader, Fabric API, and Java 25+, add this jar to `mods`.
2. Start the server and find `ATTR ` lines in the console or `logs/latest.log`.
3. Compare the IDs and names against the exact server mod set. Do not treat a matching number alone as proof that any mod caused a disconnect.
4. Remove the diagnostic jar after collecting output.

## Artifacts

- Built jar: `build/libs/attr43-diagnostic-1.0.0.jar`.
- Resource pack: none.
- Listing: `LISTING.md`.
- GitHub repository: `https://github.com/1Chael/attr43-diagnostic` (private during review).
