## Contribution

Brainless Spawners is made for the whole 1.7.10 community. Bugfixes, new spawner integrations and new configs are
welcome.

If you want to add a new feature, please open an issue first. A good fit for this mod:
- Is about spawned mobs and their AI
- Can be turned off or changed in the config
- Does not require any mod other than the hard dependencies

New integrations go in `mixins/late/<mod>` and need an entry in `Mixins`, a mod id in `TargetedMod` and a toggle in
`IntegrationConfig`. Boss spawners and the vanilla spawner are out of scope.

AI tools are allowed, but a human must have read and understood the code before it is merged.
