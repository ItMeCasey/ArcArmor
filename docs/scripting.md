# Scripting

ModJS and KubeJS are optional. Both see an `ArcArmor` global in startup and server scripts (`global.ArcArmor` for KubeJS, through a
helper file written once to `kubejs/startup_scripts/arcarmor.js`). KubeJS has no 26.3 build yet.

## Recipes

Parts, the Spark pieces and the chips are Assembly Table recipes (`arcdriller:assembly`). The upgrades to Arc, Storm and
Singularity are `minecraft:smithing_transform`. All are datapack JSON, so datapacks and script recipe events change them.

## Events

`ArcArmor.on(name, event => ...)`. A reload drops the listeners of the scripts being reloaded.

| Name | When | `subject()` | `amount()` |
|---|---|---|---|
| `absorbed` | the shield took part of a hit | the damage type | health points absorbed |
| `pushback` | hostile mobs or projectiles were thrown back | empty | how many |
| `last_stand` | a killing blow was stopped | the damage type | health the player was left with |

Every event has `name()`, `player()`, `dimension()`, `x()`, `y()`, `z()`.

## Reads

| Call | Gives |
|---|---|
| `slots('storm', 'chestplate')` | the chips that piece takes, in slot order |
| `tierStats('arc')` | `absorption`, `energyPerHeart`, `capacity`, `maxChipLevel` |
| `capacity('arc', 3)` | FE a piece of that tier holds with that Capacity level |
| `worn(playerName)` | each worn piece: `item`, `energy`, `capacity`, `augments`; null if the player is not online |
