package tiago.brainlessspawners.mixins;

import org.jetbrains.annotations.NotNull;

import com.gtnewhorizon.gtnhmixins.builders.IMixins;
import com.gtnewhorizon.gtnhmixins.builders.MixinBuilder;

import tiago.brainlessspawners.config.IntegrationConfig;

public enum Mixins implements IMixins {
    // spotless:off

    // make sure to leave a trailing comma
    BRAINLESS_MOBS(new MixinBuilder("Lets mobs exist without AI")
        .addCommonMixins(
            "minecraft.MixinEntityLivingBase_SkipAI",
            "minecraft.MixinEntityLiving_Brainless",
            "minecraft.MixinEntitySlime_Brainless")
        .setPhase(Phase.EARLY)),
    DRACONIC_EVOLUTION(new MixinBuilder("Adds the upgrade to Draconic Evolution's Stabilized Mob Spawner")
        .addCommonMixins(
            "draconicevolution.MixinCustomSpawner",
            "draconicevolution.MixinCustomSpawnerBaseLogic",
            "draconicevolution.MixinTileCustomSpawner")
        .setPhase(Phase.LATE)
        .setApplyIf(() -> IntegrationConfig.enableDraconicEvolution)
        .addRequiredMod(TargetedMod.DRACONIC_EVOLUTION)),
    ; // leave trailing semicolon
    // spotless:on

    private final MixinBuilder builder;

    Mixins(MixinBuilder builder) {
        this.builder = builder;
    }

    @NotNull
    @Override
    public MixinBuilder getBuilder() {
        return this.builder;
    }
}
