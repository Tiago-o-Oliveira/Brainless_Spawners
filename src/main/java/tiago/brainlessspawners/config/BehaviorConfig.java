package tiago.brainlessspawners.config;

import com.gtnewhorizon.gtnhlib.config.Config;

import tiago.brainlessspawners.BrainlessSpawners;

@Config(modid = BrainlessSpawners.MODID, category = "behavior")
@Config.LangKey("brainlessspawners.config.behavior")
public class BehaviorConfig {

    @Config.Comment("Can endermen without AI still teleport, for example when they are hit")
    @Config.DefaultBoolean(false)
    public static boolean allowEndermanTeleport;

    @Config.Comment("Do slimes and magma cubes without AI still hurt players that touch them")
    @Config.DefaultBoolean(false)
    public static boolean allowSlimeContactDamage;

    @Config.Comment("Do slimes and magma cubes that split from one without AI also have no AI")
    @Config.DefaultBoolean(true)
    public static boolean splitSlimesInherit;
}
