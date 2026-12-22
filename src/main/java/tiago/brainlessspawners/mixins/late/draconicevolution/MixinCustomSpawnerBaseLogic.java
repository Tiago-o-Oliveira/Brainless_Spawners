package tiago.brainlessspawners.mixins.late.draconicevolution;

import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.brandon3055.draconicevolution.common.tileentities.CustomSpawnerBaseLogic;

import tiago.brainlessspawners.api.BrainlessAPI;
import tiago.brainlessspawners.api.IBrainlessSpawner;

@Mixin(value = CustomSpawnerBaseLogic.class, remap = false)
public abstract class MixinCustomSpawnerBaseLogic implements IBrainlessSpawner {

    @Unique
    private static final String BRAINLESS$TAG = "BrainlessUpgrade";

    @Unique
    private ItemStack brainless$upgrade;

    @Override
    public ItemStack getBrainlessUpgrade() {
        return brainless$upgrade;
    }

    @Override
    public void setBrainlessUpgrade(ItemStack upgrade) {
        brainless$upgrade = upgrade;
    }

    @ModifyArg(
        method = "spawnEntity",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/World;spawnEntityInWorld(Lnet/minecraft/entity/Entity;)Z",
            remap = true))
    private Entity brainless$onSpawn(Entity entity) {
        BrainlessAPI.onSpawnerSpawn(this, entity);
        return entity;
    }

    // The tile entity also syncs to the client through these two
    @Inject(method = "writeToNBT", at = @At("TAIL"))
    private void brainless$write(NBTTagCompound tag, CallbackInfo ci) {
        if (brainless$upgrade != null) tag.setTag(BRAINLESS$TAG, brainless$upgrade.writeToNBT(new NBTTagCompound()));
    }

    @Inject(method = "readFromNBT", at = @At("TAIL"))
    private void brainless$read(NBTTagCompound tag, CallbackInfo ci) {
        brainless$upgrade = tag.hasKey(BRAINLESS$TAG)
            ? ItemStack.loadItemStackFromNBT(tag.getCompoundTag(BRAINLESS$TAG))
            : null;
    }
}
