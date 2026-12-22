package tiago.brainlessspawners.common;

import java.util.Arrays;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.boss.IBossDisplayData;

import tiago.brainlessspawners.config.GeneralConfig;

public final class MobFilter {

    private MobFilter() {}

    public static boolean canBeBrainless(Entity entity) {
        if (entity instanceof IBossDisplayData && !GeneralConfig.allowBosses) return false;
        boolean listed = Arrays.asList(GeneralConfig.mobList)
            .contains(EntityList.getEntityString(entity));
        return listed == GeneralConfig.mobListIsWhitelist;
    }
}
