package tiago.brainlessspawners.api;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

import org.jetbrains.annotations.Nullable;

import tiago.brainlessspawners.common.IBrainlessMob;
import tiago.brainlessspawners.common.MobFilter;
import tiago.brainlessspawners.config.GeneralConfig;

public final class BrainlessAPI {

    private BrainlessAPI() {}

    public static boolean isBrainless(@Nullable Entity entity) {
        return entity instanceof IBrainlessMob mob && mob.brainless$isBrainless();
    }

    /**
     * Turns the AI of a mob off or back on. Only does something for {@link EntityLiving}, and has to be called on the
     * server. The state is saved with the mob. This ignores the mob list in the config.
     */
    public static void setBrainless(@Nullable Entity entity, boolean brainless) {
        if (entity instanceof IBrainlessMob mob) mob.brainless$setBrainless(brainless);
    }

    /**
     * Turns off the AI of a mob that the spawner is about to spawn, if the spawner is upgraded and the config allows it
     * for that mob. Also covers its mount and its rider, such as the skeleton of a spider jockey.
     */
    public static void onSpawnerSpawn(IBrainlessSpawner spawner, Entity entity) {
        if (!spawner.isBrainless()) return;
        for (Entity part : new Entity[] { entity, entity.ridingEntity, entity.riddenByEntity }) {
            if (part instanceof EntityLiving && MobFilter.canBeBrainless(part)) setBrainless(part, true);
        }
    }

    /**
     * Removes the upgrade from the spawner and drops it in the world, unless the config says it is lost.
     */
    public static void dropUpgrade(IBrainlessSpawner spawner, World world, int x, int y, int z) {
        ItemStack upgrade = spawner.getBrainlessUpgrade();
        if (world.isRemote || upgrade == null) return;
        spawner.setBrainlessUpgrade(null);
        if (GeneralConfig.returnUpgradeOnBreak) {
            world.spawnEntityInWorld(new EntityItem(world, x + 0.5, y + 0.5, z + 0.5, upgrade));
        }
    }
}
