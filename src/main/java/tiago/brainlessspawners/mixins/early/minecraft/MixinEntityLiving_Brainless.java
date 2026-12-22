package tiago.brainlessspawners.mixins.early.minecraft;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import tiago.brainlessspawners.common.IBrainlessMob;

@Mixin(EntityLiving.class)
public abstract class MixinEntityLiving_Brainless extends EntityLivingBase implements IBrainlessMob {

    @Unique
    private static final String BRAINLESS$TAG = "BrainlessMob";

    @Unique
    private boolean brainless$brainless;

    private MixinEntityLiving_Brainless(World world) {
        super(world);
    }

    @Shadow
    protected abstract void despawnEntity();

    @Shadow
    public abstract EntityLivingBase getAttackTarget();

    @Shadow
    public abstract void setAttackTarget(EntityLivingBase target);

    @Override
    public boolean brainless$isBrainless() {
        return brainless$brainless;
    }

    @Override
    public void brainless$setBrainless(boolean brainless) {
        brainless$brainless = brainless;
    }

    @Override
    public void brainless$updateWithoutAI() {
        ++entityAge;
        despawnEntity();
        // Unlike other monsters, ghasts leave peaceful worlds as part of their AI
        if ((Object) this instanceof EntityGhast && worldObj.difficultySetting == EnumDifficulty.PEACEFUL) setDead();

        // Stop whatever the AI was doing, in case it was turned off mid-game
        isJumping = false;
        moveStrafing = 0F;
        moveForward = 0F;
        randomYawVelocity = 0F;

        // Being hit still sets a target, and some mobs act on it outside of their AI (blazes fly up to it)
        if (getAttackTarget() != null) setAttackTarget(null);
        if ((Object) this instanceof EntityCreature creature && creature.getEntityToAttack() != null) {
            creature.setTarget(null);
        }
    }

    @Inject(method = "writeEntityToNBT", at = @At("TAIL"))
    private void brainless$write(NBTTagCompound tag, CallbackInfo ci) {
        if (brainless$brainless) tag.setBoolean(BRAINLESS$TAG, true);
    }

    @Inject(method = "readEntityFromNBT", at = @At("TAIL"))
    private void brainless$read(NBTTagCompound tag, CallbackInfo ci) {
        brainless$brainless = tag.getBoolean(BRAINLESS$TAG);
    }
}
