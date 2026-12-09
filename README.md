# TacticalJS

[KubeJS](https://kubejs.com/) & [LR Tactical (LesRaisins Tactical Equipments)](https://www.curseforge.com/minecraft/mc-mods/tacz-lesraisins-tactical-equipements) integration.

This project contains AI generated contents.


### Dependencies

| Mod | Tested version |
|---|---|
| Forge | 47.4.28 | 
| Minecraft | 1.20.1 | 
| KubeJS| 2001.6.5-build.26 | 
| LesRaisins Tactical Equipments | 0.4.4 |
| TaCZ JS | 1.5.0 |

> While the project doesn't depend on TaCZ, you still have to install it since it's the dependency of LR Tactical and TaCZ JS.
>
> KubeJS additionally requires Rhino and Architectury API at runtime.

### Events

All events are registered on `TJSServerEvents`.

| Event | Available in | Description |
|---|---|---|
| `throwableIndexLoad` | startup / server | Before a throwable index JSON is parsed |
| `meleeIndexLoad` | startup / server | Before a melee weapon index JSON is parsed |
| `consumableIndexLoad` | startup / server | Before a consumable index JSON is parsed |
| `meleeAttack` | server | Before a melee attack is resolved |
| `throwableThrow` | server | Before a throwable is created and thrown |

`indexLoad` events can edit the JSON (`event.json`, `event.setJson(...)`) or remove the entry. `meleeAttack` and `throwableThrow` are gameplay events; call `event.cancel()` to stop the action.

### Examples

See [docs/EXAMPLES.md](docs/EXAMPLES.md) for full script examples (modify, remove, event object reference).

A self-test script is available at [examples/tacticaljs_selftest.js](examples/tacticaljs_selftest.js).

### License

GNU General Public License v3.0, see [LICENSE](LICENSE).


### Credits

- [TaCZ JS](https://github.com/gizmo-ds/taczjs-mod) / Gizmo — event base class and overall approach
- [LR Tactical](https://www.curseforge.com/minecraft/mc-mods/tacz-lesraisins-tactical-equipements) / LesRaisins Studio
- [TaCZ](https://www.curseforge.com/minecraft/mc-mods/timeless-and-classics-zero)
- [KubeJS](https://kubejs.com/) / LatvianModder
- Forge and Minecraft
