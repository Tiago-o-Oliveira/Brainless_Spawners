package tiago.brainlessspawners.config;

import com.gtnewhorizon.gtnhlib.config.Config;

import tiago.brainlessspawners.BrainlessSpawners;

@Config(modid = BrainlessSpawners.MODID, category = "integrations")
@Config.LangKey("brainlessspawners.config.integrations")
public class IntegrationConfig {

    @Config.Comment({ "Support the Stabilized Mob Spawner of Draconic Evolution",
        "Upgrades in placed spawners are lost if you turn this off" })
    @Config.DefaultBoolean(true)
    @Config.RequiresMcRestart
    public static boolean enableDraconicEvolution;
}
