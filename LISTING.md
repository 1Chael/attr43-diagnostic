Name: ATTR43 Diagnostic
Slug: attr43-diagnostic
Summary: Logs the built-in attribute registry's numeric IDs and names after a Fabric server starts.
Description: A small server-side diagnostic for inspecting attribute registry IDs in a particular Minecraft 26.2 Fabric setup. It prints each built-in attribute's numeric ID and namespaced key to the server log after startup. It registers no attributes and does not prove which mod caused a protocol mismatch. Install the jar on a disposable dedicated server with Fabric Loader, Fabric API, and Java 25+, start the server, and search `logs/latest.log` for `ATTR ` lines. Remove the jar after diagnosis. A real client and any protocol-translation failure are untested. This independent project is not affiliated with Minecraft, Fabric, ViaVersion, or Polymer. No third-party code/assets are included.
Categories/tags: Utility; Server-side; Diagnostic
Environment: Server
Minecraft / loader / version / release type: Minecraft 26.2; Fabric Loader >=0.19.5; Java >=25; version 1.0.0; release type unreviewed
Dependencies: Required: Fabric Loader >=0.19.5, Fabric API, Minecraft ~26.2, Java >=25. Optional: none.
License: MIT
Source URL / issue URL: https://github.com/1Chael/attr43-diagnostic (private during review); no issue tracker yet.
Changelog: 1.0.0 logs built-in attribute registry IDs and names after server startup.
Modrinth disclosures: Derivative content: no. AI content: almost all code was AI-written; user supplied goal/design direction, AI (Claude orchestrator and local subagents) executed code changes; listing text AI-assisted. Status: LIKELY REJECTED because the user reports the project is almost entirely AI-written.
Icon/gallery: User supplies a 400x400 icon and real screenshots if desired; no AI images.
