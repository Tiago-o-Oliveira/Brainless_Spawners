package tiago.brainlessspawners;

import net.minecraftforge.common.MinecraftForge;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import tiago.brainlessspawners.common.BrainlessEventHandler;
import tiago.brainlessspawners.common.UpgradeItems;

@Mod(
    modid = BrainlessSpawners.MODID,
    version = Tags.VERSION,
    name = BrainlessSpawners.MODNAME,
    acceptedMinecraftVersions = "[1.7.10]",
    dependencies = "required-after:gtnhlib@[0.11.23,);after:DraconicEvolution;")
public class BrainlessSpawners {

    public static final String MODID = "brainlessspawners";
    public static final String MODNAME = "Brainless Spawners";
    public static final Logger LOG = LogManager.getLogger(MODID);

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new BrainlessEventHandler());
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        UpgradeItems.logInvalidEntries();
    }
}
