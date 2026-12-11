## BiteDisplays 1.2.0

BiteDisplays now runs on Minecraft 26.4, and the developer API can change how an NPC looks at runtime.

### Changed: Minecraft 26.4

- Built against the 26.4 Spigot and Paper APIs and declares `api-version: 26.4`, so it needs a 26.4 server. Spigot, Paper and Purpur are all supported, as before. Servers still on 26.3 should stay on 1.1.1.

### New: runtime NPC overrides (developer API)

- **`BiteDisplaysApi.setNpcOverride(plugin, displayId, name, description, skinValue, skinSignature)`** shows another name, description and/or skin on an NPC without touching what's saved. A `null` part keeps the saved one. Text is MiniMessage or legacy codes, and the skin is a signed `textures` property.
- Nothing is written to `entities.json` and no change event fires, so calling it often is cheap. The override survives chunk unloads and `/bd reload`. Edits like `/bd name` or `/bd skin` change what's saved, which shows once the override is cleared.
- **`clearNpcOverride(plugin, displayId)`** removes it. Overrides also end when the NPC is removed, the server stops, or the owning plugin disables (cleared for you).
- One override per NPC: another plugin's replaces yours. An all-null override only clears the calling plugin's own override.
- Both calls return `false` when the ID isn't an NPC (or, for `clearNpcOverride`, when your plugin has no override on it). Plugins that also support 1.1.x can check for the method with reflection first. See "For developers" in the README.

### Upgrade notes

- Upgrading is a jar swap. There are no `messages.yml` changes; `config.yml`'s `version:` line moves to 1.2.0.
- Everything in 1.1.1 still applies, including the data-safety fixes for late-loading worlds.
