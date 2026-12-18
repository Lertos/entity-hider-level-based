# Combat Level Hider

Combat Level Hider is a RuneLite plugin that lets you choose which players you see in Old School RuneScape based on their combat level.

By default, you see players at your combat level or below. As you level up, the cutoff rises with you. Friends and clan members stay visible, and filtering pauses in the Wilderness and on PvP worlds.

## Choose who you see

Open **Combat Level Hider** in RuneLite’s plugin settings. Use **Combat level tolerance** for a cutoff that follows your character, or turn on **Use Level Range** to set fixed limits.

Here’s how each option works if you’re combat level **50**. These examples assume filtering is active and the other player has no friend or clan exception.

| Who you want to see | Use Level Range | What to set |
| --- | :---: | --- |
| Your level and below | Off | Tolerance `0` |
| Up to level 55 | Off | Tolerance `5` |
| Level 35 and below | On | Minimum `0`, maximum `35` |
| Levels 40 through 60 | On | Minimum `40`, maximum `60` |
| Only level 50 | On | Minimum `50`, maximum `50` |

**Both endpoints count.** A range of 40–60 includes players at levels 40 and 60. While the range is on, the plugin ignores tolerance. Turn the range off to use your saved tolerance again.

## Settings

| Setting | Default | Effect |
| --- | :---: | --- |
| Always show friends | On | Keeps friends visible outside your level limits. |
| Always show clan members | On | Keeps clan members visible outside your level limits. |
| Disable in PvP | On | Pauses filtering in the Wilderness and everywhere on PvP worlds. |
| Combat level tolerance | `0` | Adds this many levels to your own combat level to set the cutoff. |
| Use Level Range | Off | Switches to the fixed minimum and maximum below. |
| Minimum Combat Level | `0` | Lowest level shown when using a fixed range. |
| Maximum Combat Level | `126` | Highest level shown when using a fixed range. |

All numeric settings accept values from `0` to `126`. Keep the minimum at or below the maximum. If the minimum is higher, no combat level matches the range.

## Visibility exceptions

- Your character always stays visible, even when you’re outside your own range.
- The plugin leaves NPCs, monsters, and other non-player entities alone.
- If either combat level is unavailable, the plugin keeps the other player visible until it can compare levels.

> [!WARNING]
> Hidden players can still see and interact with you. Keep **Disable in PvP** enabled so you can see other players in the Wilderness and on PvP worlds.
****