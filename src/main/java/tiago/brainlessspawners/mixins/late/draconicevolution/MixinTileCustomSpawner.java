package tiago.brainlessspawners.mixins.late.draconicevolution;

import net.minecraft.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import com.brandon3055.draconicevolution.common.tileentities.CustomSpawnerBaseLogic;
import com.brandon3055.draconicevolution.common.tileentities.TileCustomSpawner;

import tiago.brainlessspawners.api.IBrainlessSpawner;

@Mixin(value = TileCustomSpawner.class, remap = false)
public abstract class MixinTileCustomSpawner implements IBrainlessSpawner {

    @Shadow
    public abstract CustomSpawnerBaseLogic getBaseLogic();

    @Override
    public ItemStack getBrainlessUpgrade() {
        return ((IBrainlessSpawner) getBaseLogic()).getBrainlessUpgrade();
    }

    @Override
    public void setBrainlessUpgrade(ItemStack upgrade) {
        ((IBrainlessSpawner) getBaseLogic()).setBrainlessUpgrade(upgrade);
    }
}
