# KatsuAvatars

**Obtain players' heads easily with placeholders!**

KatsuAvatars is a Minecraft Spigot/Paper plugin that allows you to display player avatars anywhere PlaceholderAPI is supported. Add a unique visual touch to your server with player heads in TAB, scoreboards, action bars, chat, GUIs, and more.

## Features

- **Player Avatars:** Display your own head or other players' heads.
- **Multiple Sizes:** Choose between different avatar sizes.
- **PlaceholderAPI Integration:** Display avatars anywhere PlaceholderAPI is supported.
- **Custom Textures:** Display player heads using custom textures.
- **Skin Compatibility:** Supports SkinRestorer.
- **Plugin Compatibility:** Supports integrations with ItemsAdder and Oraxen.
- **Performance Optimizations:** Optimized avatar processing and caching.

## Requirements

- Spigot or Paper server.
- [PlaceholderAPI](https://www.spigotmc.org/resources/placeholderapi.6245/).
- Compatible Minecraft version.

## Installation

1. Download the latest KatsuAvatars release.
2. Download and install PlaceholderAPI.
3. Place both `.jar` files inside your server's `plugins` folder.
4. Restart your server.
5. Configure the plugin and resource pack if required.

## Placeholders

KatsuAvatars provides placeholders to display player avatars.

### Your Own Avatar

| Placeholder | Description |
|---|---|
| `%katsu_avatar_SMALL%` | Displays your avatar in small size. |
| `%katsu_avatar_MEDIUM%` | Displays your avatar in medium size. |
| `%katsu_avatar_NORMAL%` | Displays your avatar in normal size. |
| `%katsu_avatar_LARGE%` | Displays your avatar in large size. |
| `%katsu_avatar_GIANT%` | Displays your avatar in giant size. |

### Other Players' Avatars

Use the following format:

```text
%katsu_player_<PLAYER_NAME>_<SIZE>%
```

Examples:

```text
%katsu_player_dream%
%katsu_player_dream_SMALL%
%katsu_player_dream_MEDIUM%
%katsu_player_dream_NORMAL%
%katsu_player_dream_LARGE%
%katsu_player_dream_GIANT%
```

Replace `<PLAYER_NAME>` with the desired player's username and `<SIZE>` with the desired avatar size.

**Performance tip:** When displaying your own avatar, prefer `%katsu_avatar_<SIZE>%` instead of `%katsu_player_<YOUR_NAME>_<SIZE>%`.

## Compatibility

KatsuAvatars supports:

- Spigot
- Paper
- PlaceholderAPI
- SkinRestorer
- ItemsAdder
- Oraxen

For detailed Minecraft version compatibility and integration instructions, visit the official resource page.

## Documentation

- [SpigotMC Resource](https://www.spigotmc.org/resources/115998/)
- [GitHub Repository](https://github.com/rxbertoo/katsu-avatars)
- [PlaceholderAPI](https://www.spigotmc.org/resources/placeholderapi.6245/)

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.

---

**Made for the Minecraft community.**
