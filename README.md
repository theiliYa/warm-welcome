# WarmWelcome

A small [Paper](https://papermc.io/) plugin that replaces the default join and quit messages with configurable ones, and optionally shows a title when a player joins.

## Features

- Configurable **join**, **first-join** and **quit** messages
- Uses [MiniMessage](https://docs.advntr.dev/minimessage/format.html) formatting (colors, bold, gradients and more)
- `<player>` placeholder replaced with the player's name
- `<online>` placeholder replaced with the number of online players
- Optional welcome **title** and subtitle with configurable timings
- Option to show the title only to first-time players (`title.only-first-join`)
- `/warmwelcome reload` command to apply config changes without restarting
- No dependencies beyond Paper

## Requirements

- Paper 1.21+ (tested on Paper 1.21.11, build 133)
- Java 21 or newer

## Install

1. Download `WarmWelcome-1.0.0.jar` from the [Releases](../../releases) page.
2. Put it in your server's `plugins/` folder.
3. Start the server once, then edit `plugins/WarmWelcome/config.yml`.
4. Run `/warmwelcome reload` in-game or from the console.

## Configuration

```yaml
messages:
  join: "<green>+</green> <gray><player> joined the server.</gray> <dark_gray>(<online> online)</dark_gray>"
  first-join: "<gold><bold>Welcome to the server, <player>!</bold></gold> <yellow>This is your first time here.</yellow>"
  quit: "<red>-</red> <gray><player> left the server.</gray>"

title:
  enabled: true
  only-first-join: false
  title: "<gold>Welcome!</gold>"
  subtitle: "<gray>Have fun, <player>.</gray>"
  fade-in-ticks: 10
  stay-ticks: 60
  fade-out-ticks: 10
```

- Set a message to `""` to disable it.
- Times are in ticks (20 ticks = 1 second).

## Commands and permissions

| Command | Description | Permission |
|---------|-------------|------------|
| `/warmwelcome reload` | Reloads `config.yml` | `warmwelcome.admin` (default: op) |

## Build from source

```bash
mvn package
```

The jar is written to `target/WarmWelcome-1.0.0.jar`.

## License

MIT
