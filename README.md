# Loya

Client-side Fabric mod for Minecraft **1.21.11**.

## Development

- Java 21
- Fabric Loader 0.18.1
- Fabric API 0.141.7+1.21.11
- Fabric Loom 1.14.10
- Yarn mappings 1.21.11+build.5

Run a development client:

```sh
gradle runClient
```

Build the mod:

```sh
gradle build
```

The jar is created in `build/libs/`.

## Controls

- **Right Shift** — open ClickGUI
- **Escape** — close ClickGUI
- **Ctrl + F** — focus module filtering
- Click a module row to toggle it

This repository starts with the UI foundation. Module behavior and the detailed reference-matched settings/HUD widgets will be implemented in follow-up passes.
