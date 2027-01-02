# <img src=".github/readme-logo.png" alt="" width="38"> Dipo's Money Mod

[![Build](https://github.com/dipo33/DipoMoneyMod/actions/workflows/build.yml/badge.svg?branch=mc/1.12.2)](https://github.com/dipo33/DipoMoneyMod/actions/workflows/build.yml?query=branch%3Amc%2F1.12.2)

A Minecraft Forge mod that adds Euro money to the game.
This branch is for **Minecraft 1.12.2**.

[CurseForge](https://www.curseforge.com/minecraft/mc-mods/dipos-money-mod) · [Issues](https://github.com/dipo33/DipoMoneyMod/issues)

## Features

- Euro coins from 0.01€ to 2.00€ and banknotes from 5€ to 500€
- Crafting recipes for exchanging between denominations
- Wallet that can pick up money automatically
- ATM and PIN-protected credit cards for keeping money in a bank account
- Exchanger villager who trades money for gold ingots and emeralds, and back
- Money dropped by mobs

## Versions

Each Minecraft version lives on its own branch.

| Minecraft | Branch |
|---|---|
| [1.16.5](https://github.com/dipo33/DipoMoneyMod/tree/mc/1.16.5) | `mc/1.16.5` |
| [1.15.2](https://github.com/dipo33/DipoMoneyMod/tree/mc/1.15.2) | `mc/1.15.2` |
| [1.13.2](https://github.com/dipo33/DipoMoneyMod/tree/mc/1.13.2) | `mc/1.13.2` |
| [1.12.2](https://github.com/dipo33/DipoMoneyMod/tree/mc/1.12.2) | `mc/1.12.2` |
| [1.7.10](https://github.com/dipo33/DipoMoneyMod/tree/mc/1.7.10) | `mc/1.7.10` |

## Building

You need JDK 25. Gradle downloads the other JDKs it needs.

```sh
./gradlew build      # the jar ends up in build/1.12.2/libs
./gradlew runClient  # starts a development client in run/1.12.2/client
```

On NixOS, run the same commands inside `nix-shell`.

## License

[MIT](LICENSE)
