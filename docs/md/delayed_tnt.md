# Delayed TNT

Status legend: todo -> implemented -> done. Ask for testing before moving from implemented to done.

## Ownership

- Owner: This Codex instance maintains the Delayed TNT mod and handles all related tasks.
- MCP mod is a separate tool owned by another Codex instance; use it for testing only.
- Build note: after each build, copy the latest jar to `D:\b\Mine\GIT_Work\minecraft\mod_builds` (overwrite), and rename to `delayed_tnt-<mc_version>-<mod_version>.jar` (mc version first).

## Features

| Feature | Status | Notes |
| --- | --- | --- |
| Delayed TNT block | implemented | Crafted shapeless from TNT + string. |
| Fuse time 6x longer | implemented | 480 ticks (6x vanilla 80). |
| Explosion 2x stronger | implemented | Explosion power 8.0F. |
