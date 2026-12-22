package tiago.brainlessspawners.api;

import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.Nullable;

/**
 * Implement this on a spawner's tile entity to make it accept the no-AI upgrade.
 * <p>
 * The implementation has to save the upgrade with the tile entity, call {@link BrainlessAPI#onSpawnerSpawn} right
 * before it spawns a mob, and call {@link BrainlessAPI#dropUpgrade} when its block is broken.
 */
public interface IBrainlessSpawner {

    /**
     * @return the item the spawner was upgraded with, or null if it is not upgraded
     */
    @Nullable
    ItemStack getBrainlessUpgrade();

    void setBrainlessUpgrade(@Nullable ItemStack upgrade);

    default boolean isBrainless() {
        return getBrainlessUpgrade() != null;
    }
}
