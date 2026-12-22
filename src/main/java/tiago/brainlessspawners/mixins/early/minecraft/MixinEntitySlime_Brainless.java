package tiago.brainlessspawners.mixins.early.minecraft;

import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.player.EntityPlayer;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import tiago.brainlessspawners.api.BrainlessAPI;
import tiago.brainlessspawners.config.BehaviorConfig;

@Mixin(EntitySlime.class)
public abstract class MixinEntitySlime_Brainless {

    // Dead slimes spawn their smaller slimes here
    @ModifyArg(
        method = "setDead",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/World;spawnEntityInWorld(Lnet/minecraft/entity/Entity;)Z"))
    private Entity brainless$inherit(Entity child) {
        if (BehaviorConfig.splitSlimesInherit && BrainlessAPI.isBrainless((Entity) (Object) this)) {
            BrainlessAPI.setBrainless(child, true);
        }
        return child;
    }

    // Slimes attack by touching the player instead of through their AI
    @Inject(method = "onCollideWithPlayer", at = @At("HEAD"), cancellable = true)
    private void brainless$noContactDamage(EntityPlayer player, CallbackInfo ci) {
        if (!BehaviorConfig.allowSlimeContactDamage && BrainlessAPI.isBrainless((Entity) (Object) this)) ci.cancel();
    }
}
