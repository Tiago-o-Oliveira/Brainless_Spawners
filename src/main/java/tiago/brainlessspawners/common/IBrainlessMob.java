package tiago.brainlessspawners.common;

/**
 * Implemented by every EntityLiving through a mixin. Other mods should use BrainlessAPI instead.
 */
public interface IBrainlessMob {

    boolean brainless$isBrainless();

    void brainless$setBrainless(boolean brainless);

    /**
     * Does the upkeep that vanilla only does as part of the AI, such as despawning.
     */
    void brainless$updateWithoutAI();
}
