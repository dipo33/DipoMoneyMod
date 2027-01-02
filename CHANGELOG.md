# Changelog

## 2.0.0

### Before you upgrade

- Back up your world before upgrading.
- Your settings, bank balances and credit cards are carried over.
- One emerald is now worth 3€ in new config files. Existing ones keep their value.

### Multiplayer

Earlier versions were very buggy in multiplayer, often to the point of being unusable. This release fixes that.

- The ATM is now run by the server, fixing many problems with cards, PINs and balances
- Withdrawing a negative amount no longer adds money

### New and improved

- Wallet can pick money up automatically (with an on/off button) and holds credit cards
- The exchanger villager trades both emeralds and gold ingots, in both directions
- Every mob can be set to drop money in the config
- Italian translation
- Smoother scrolling text on the ATM display
- Nicer `€` sign in item names and on the ATM
- Mobs from other mods can be set to drop money in the config
- Credit cards show their owner in the tooltip
- The ATM shows how many PIN attempts are left when a card had wrong ones

### Fixed

- Wallets and credit cards keep their contents in creative mode
- Hoppers can no longer take deposits out of an ATM or fill its output
- Mobs no longer drop money when `doMobLoot` is off, and baby animals drop none
- Many more smaller bug fixes and improvements
