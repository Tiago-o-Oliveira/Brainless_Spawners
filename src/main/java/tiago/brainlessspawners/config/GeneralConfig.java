package tiago.brainlessspawners.config;

import com.gtnewhorizon.gtnhlib.config.Config;

import tiago.brainlessspawners.BrainlessSpawners;

@Config(modid = BrainlessSpawners.MODID, category = "general")
@Config.LangKey("brainlessspawners.config.general")
public class GeneralConfig {

    @Config.Comment({ "Items that upgrade a spawner when right-clicked on it. Leave empty to disable upgrading.",
        "Format: modid:name, modid:name:meta or modid:name:* for any meta" })
    @Config.DefaultStringList({ "minecraft:ender_eye" })
    public static String[] upgradeItems;

    @Config.Comment("Should breaking an upgraded spawner drop the upgrade item")
    @Config.DefaultBoolean(true)
    public static boolean returnUpgradeOnBreak;

    @Config.Comment("Mobs that upgraded spawners treat differently, by entity id. Examples: Zombie, LavaSlime")
    @Config.DefaultStringList({})
    public static String[] mobList;

    @Config.Comment({ "true: only the mobs in mobList lose their AI",
        "false: every mob except those in mobList loses its AI" })
    @Config.DefaultBoolean(false)
    public static boolean mobListIsWhitelist;

    @Config.Comment("Should bosses from upgraded spawners lose their AI too")
    @Config.DefaultBoolean(false)
    public static boolean allowBosses;
}
