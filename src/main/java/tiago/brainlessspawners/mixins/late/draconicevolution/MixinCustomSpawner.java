package tiago.brainlessspawners.mixins.late.draconicevolution;

import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.brandon3055.draconicevolution.common.blocks.CustomSpawner;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import tiago.brainlessspawners.api.BrainlessAPI;
import tiago.brainlessspawners.api.IBrainlessSpawner;
import tiago.brainlessspawners.common.UpgradeItems;

@Mixin(CustomSpawner.class)
public abstract class MixinCustomSpawner {

    // The server applies the upgrade before it gets here. This only keeps the client from
    // printing the spawner's info to chat for that same click.
    @Inject(method = "onBlockActivated", at = @At("HEAD"), cancellable = true)
    private void brainless$onActivated(World world, int x, int y, int z, EntityPlayer player, int side, float hitX,
        float hitY, float hitZ, CallbackInfoReturnable<Boolean> cir) {
        if (world.isRemote && world.getTileEntity(x, y, z) instanceof IBrainlessSpawner spawner
            && !spawner.isBrainless()
            && UpgradeItems.isUpgrade(player.getHeldItem())) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "breakBlock", at = @At("HEAD"))
    private void brainless$onBreak(World world, int x, int y, int z, Block block, int meta, CallbackInfo ci) {
        if (world.getTileEntity(x, y, z) instanceof IBrainlessSpawner spawner) {
            BrainlessAPI.dropUpgrade(spawner, world, x, y, z);
        }
    }

    @ModifyReturnValue(method = "getDisplayData", at = @At("RETURN"), remap = false)
    private List<String> brainless$addHudLine(List<String> lines, World world, int x, int y, int z) {
        if (!(world.getTileEntity(x, y, z) instanceof IBrainlessSpawner spawner)) return lines;
        if (spawner.isBrainless()) {
            lines.add(StatCollector.translateToLocal("brainlessspawners.hud.active"));
        } else {
            ItemStack upgrade = UpgradeItems.getFirst();
            if (upgrade != null) lines.add(
                StatCollector.translateToLocalFormatted("brainlessspawners.hud.inactive", upgrade.getDisplayName()));
        }
        return lines;
    }
}
