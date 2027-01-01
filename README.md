# ATTR43 Diagnostic

Server-side Fabric diagnostic that prints the numeric IDs and names in Minecraft's built-in attribute registry once the server has started. It registers no attributes, changes no gameplay state, and adds no network payloads.

## What it does

1. Loads on the dedicated server through Fabric's main entrypoint.
2. Waits for `ServerLifecycleEvents.SERVER_STARTED`.
3. Iterates `BuiltInRegistries.ATTRIBUTE` in registry order.
4. Writes one `ATTR <numeric-id> <namespace:path>` line per entry to the normal server log.
5. Exits with the server; it does not create a file or retain data.

The output can help identify which attribute is assigned a particular numeric ID in a specific server's registry. It does not prove which mod registered an entry, diagnose ViaVersion translation, or establish that an entry caused a client disconnect. Compare the output with the exact installed mod set and perform controlled remove/restore tests before assigning cause.

## Install and use

Requires Minecraft 26.2, Fabric Loader 0.19.5 or newer, Fabric API, and Java 25 or newer. Place the diagnostic jar in the dedicated server's `mods` directory, start that server, then search its console or `logs/latest.log` for lines beginning with `ATTR `. Remove the diagnostic jar after collecting the output.

This is a server diagnostic and has no client UI. It was not tested with a real client. Use a disposable server copy; do not use it to modify a production server.

## Data and network behavior

The mod reads the in-memory built-in attribute registry after startup. It writes registry IDs and names to the ordinary server log. It does not read player data, configuration, files, or environment variables; it writes no project-owned files; and it sends no network data. Fabric/Minecraft may still write their normal server logs.

## License and credits

The source is licensed under MIT; see [LICENSE](LICENSE). No third-party code or assets are included. Minecraft, Fabric, Fabric API, ViaVersion, and Polymer remain the property of their respective authors. This is an independent diagnostic and is not affiliated with them.

## AI disclosure

The user reports that this project was written almost entirely by AI. The user supplied the goal and design direction; AI tools (Claude orchestrator and local subagents) made the code changes. README and listing text were also prepared with AI assistance. Modrinth status: **LIKELY REJECTED** because the project is almost entirely AI-written under the user's description; disclose this fully and check current platform rules before considering a submission.
