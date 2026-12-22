package tiago.brainlessspawners.common;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;

import org.jetbrains.annotations.Nullable;

import tiago.brainlessspawners.BrainlessSpawners;
import tiago.brainlessspawners.config.GeneralConfig;

/**
 * Reads the upgrade items from the config: modid:name, modid:name:meta or modid:name:* for any meta.
 */
public final class UpgradeItems {

    private UpgradeItems() {}

    public static boolean isUpgrade(@Nullable ItemStack stack) {
        if (stack == null) return false;
        for (String entry : GeneralConfig.upgradeItems) {
            ItemStack upgrade = parse(entry);
            if (upgrade != null && OreDictionary.itemMatches(upgrade, stack, false)) return true;
        }
        return false;
    }

    /**
     * @return the first usable upgrade item, for display, or null if there is none
     */
    @Nullable
    public static ItemStack getFirst() {
        for (String entry : GeneralConfig.upgradeItems) {
            ItemStack upgrade = parse(entry);
            if (upgrade == null) continue;
            if (upgrade.getItemDamage() == OreDictionary.WILDCARD_VALUE) upgrade.setItemDamage(0);
            return upgrade;
        }
        return null;
    }

    public static void logInvalidEntries() {
        for (String entry : GeneralConfig.upgradeItems) {
            if (parse(entry) == null) BrainlessSpawners.LOG.warn("Ignoring unknown upgrade item in config: {}", entry);
        }
    }

    @Nullable
    private static ItemStack parse(String entry) {
        String[] parts = entry.trim()
            .split(":");
        if (parts.length < 2 || parts.length > 3) return null;
        Item item = (Item) Item.itemRegistry.getObject(parts[0] + ":" + parts[1]);
        if (item == null) return null;
        if (parts.length == 2) return new ItemStack(item, 1, 0);
        if (parts[2].equals("*")) return new ItemStack(item, 1, OreDictionary.WILDCARD_VALUE);
        try {
            return new ItemStack(item, 1, Integer.parseInt(parts[2]));
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
