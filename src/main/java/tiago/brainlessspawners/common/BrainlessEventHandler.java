package tiago.brainlessspawners.common;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraftforge.event.entity.living.EnderTeleportEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;

import cpw.mods.fml.common.eventhandler.Event;
import cpw.mods.fml.common.eventhandler.EventPriority;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import tiago.brainlessspawners.api.BrainlessAPI;
import tiago.brainlessspawners.api.IBrainlessSpawner;
import tiago.brainlessspawners.config.BehaviorConfig;

public class BrainlessEventHandler {

    // Runs last, so claim and protection mods get to cancel the click first
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onPlayerInteract(PlayerInteractEvent event) {
        if (event.world.isRemote || event.action != PlayerInteractEvent.Action.RIGHT_CLICK_BLOCK
            || event.useBlock == Event.Result.DENY) return;

        EntityPlayer player = event.entityPlayer;
        ItemStack held = player.getHeldItem();
        if (!UpgradeItems.isUpgrade(held)) return;

        TileEntity tile = event.world.getTileEntity(event.x, event.y, event.z);
        if (!(tile instanceof IBrainlessSpawner spawner) || spawner.isBrainless()) return;

        ItemStack upgrade = held.copy();
        upgrade.stackSize = 1;
        spawner.setBrainlessUpgrade(upgrade);
        tile.markDirty();
        event.world.markBlockForUpdate(event.x, event.y, event.z);

        if (!player.capabilities.isCreativeMode) {
            player.inventory.decrStackSize(player.inventory.currentItem, 1);
        }
        player.addChatMessage(new ChatComponentTranslation("brainlessspawners.upgrade.applied"));
        event.setCanceled(true);
    }

    @SubscribeEvent
    public void onEnderTeleport(EnderTeleportEvent event) {
        if (!BehaviorConfig.allowEndermanTeleport && BrainlessAPI.isBrainless(event.entityLiving)) {
            event.setCanceled(true);
        }
    }
}
