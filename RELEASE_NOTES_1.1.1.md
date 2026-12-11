## BiteDisplays 1.1.1

This release bundles 1.1.0 (a developer API) and 1.1.1 (a data-safety fix). **If you use Multiverse or another plugin that loads worlds after startup, update.** Earlier versions could silently delete your saved entities.

### New in 1.1.0: developer API

Other plugins can now find BiteDisplays entities and react to them. Add `BiteDisplays` to `softdepend` (or `depend`) and use `gg.bitesize.displays.api`. All calls run on the main thread.

- **`BiteDisplaysApi`:** `find(id)`, `fromBukkit(entity)`, `all()`, `bukkitEntity(id)`, `isSpawned(id)` and `bounds(id)`.
- **`BiteEntityInfo`:** a snapshot of an entity (display ID, type, location, name, NPC size).
- **Events:**
  - `BiteEntityClickEvent` is cancellable. Cancelling it skips the sound and the click command.
  - `BiteEntitySpawnEvent`
  - `BiteEntityChangeEvent`
  - `BiteEntityDespawnEvent`
- **No dependency needed:** every spawned entity, name labels and hitboxes included, carries its display ID in its persistent data under `bitedisplays:id`.
- The API works the same on Spigot, Paper and Purpur. See "For developers" in the README.

### Fixed in 1.1.1: saved entities no longer disappear

- **Late-loading worlds:** entities in worlds that load after BiteDisplays (such as Multiverse worlds) used to be skipped on startup and then wiped by the next save. They are now kept in the file and spawn when their world loads. If the world unloads, they are held again.
- **Entries that can't load:** an item that won't decode or an unknown entity type is logged and kept in `entities.json` as it was, not dropped.
- **Unreadable file:** if `entities.json` can't be parsed, BiteDisplays logs an error and never saves over it.
- **Backup:** `entities.json.bak` is a copy of the file as it was at startup, refreshed on every startup.

### Upgrade notes

- Upgrading is a jar swap. There are no config or `messages.yml` changes.
- Entities in unloaded worlds don't appear in `/bd list` or the API until their world loads.
- If entities were already lost on 1.0.0, restore them from a backup of `entities.json`. This update can't recover them.
