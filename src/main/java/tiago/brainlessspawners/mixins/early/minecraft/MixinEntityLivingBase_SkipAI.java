package tiago.brainlessspawners.mixins.early.minecraft;

import net.minecraft.entity.EntityLivingBase;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import tiago.brainlessspawners.common.IBrainlessMob;

@Mixin(EntityLivingBase.class)
public abstract class MixinEntityLivingBase_SkipAI {

    // This check guards both the task based AI and the old updateEntityActionState AI.
    // Everything physical, such as gravity and collisions, happens outside of it.
    @ModifyExpressionValue(
        method = "onLivingUpdate",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/EntityLivingBase;isClientWorld()Z"))
    private boolean brainless$skipAI(boolean runAI) {
        if (runAI && this instanceof IBrainlessMob mob && mob.brainless$isBrainless()) {
            mob.brainless$updateWithoutAI();
            return false;
        }
        return runAI;
    }
}
