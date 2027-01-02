# Changelog

## 2.0.0

### Before you upgrade

- Back up your world before upgrading.
- Settings moved to `dipomoneymod-common.toml` and are back at their defaults. If you changed any, copy them over from `dipomoneymod-client.toml`.
- Bank accounts are now shared by all dimensions. Existing ones are merged.
- One emerald is now worth 3€ by default.

### Multiplayer

Earlier versions were very buggy in multiplayer, often to the point of being unusable. This release fixes that.

- Entering a PIN no longer fails on dedicated servers
- Settings now work on dedicated servers
- The ATM is now run by the server, fixing many problems with cards, PINs and balances
- Withdrawing a negative amount no longer adds money

### New and improved

- Wallet can pick money up automatically (with an on/off button) and holds credit cards
- New players get a credit card when they first join
- Hoppers can fill and empty the ATM
- Italian translation
- Mobs from other mods can be set to drop money in the config
- Credit cards show their owner in the tooltip
- The ATM shows how many PIN attempts are left when a card had wrong ones

### Fixed

- Money left in an ATM is no longer lost when the world is reloaded
- Closed a trading loop with villagers that created endless money
- Fixed money being duplicated when picked up with a wallet
- Fixed a crash when pressing the offhand swap key in the wallet
- Wallets and credit cards keep their contents in creative mode
- Mobs no longer drop money when `doMobLoot` is off, and baby animals drop none
- Many more smaller bug fixes and improvements
