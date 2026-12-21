package org.cyclops.integratedterminals.modcompat.integratedcrafting;

import org.cyclops.cyclopscore.init.IModBase;
import org.cyclops.cyclopscore.modcompat.ICompatInitializer;
import org.cyclops.integratedterminals.core.terminalstorage.crafting.TerminalStorageTabIngredientCraftingHandlers;
import org.cyclops.integratedterminals.gametest.GameTestCraftingJobIndication;
import org.cyclops.integratedterminals.gametest.GameTestCraftingJobNotify;
import org.cyclops.integratedterminals.gametest.GameTestTerminalCraftingJobFinishedEvent;
import org.cyclops.integratedterminals.gametest.GameTestTerminalCraftingOptionMachines;
import org.cyclops.integratedterminals.gametest.GameTestTerminalCraftingPlanMissing;
import org.cyclops.integratedterminals.gametest.GameTestTerminalCraftingPlanPreview;

/**
 * @author rubensworks
 */
public class IntegratedCraftingModCompatInitializer implements ICompatInitializer {
    @Override
    public void initialize(IModBase mod) {
        TerminalStorageTabIngredientCraftingHandlerCraftingNetwork handler = TerminalStorageTabIngredientCraftingHandlers.REGISTRY.register(
                new TerminalStorageTabIngredientCraftingHandlerCraftingNetwork());
        CraftingJobFinishedToastListener.register();
        CraftingJobFinishedEventForwarder.register(handler);
    }

    /**
     * Game test classes that depend on Integrated Crafting.
     * Only call this when Integrated Crafting is loaded, as loading them crashes otherwise.
     * @return Game test classes.
     */
    public static Class<?>[] getGameTestClasses() {
        return new Class<?>[]{
                GameTestCraftingJobIndication.class,
                GameTestCraftingJobNotify.class,
                GameTestTerminalCraftingJobFinishedEvent.class,
                GameTestTerminalCraftingOptionMachines.class,
                GameTestTerminalCraftingPlanMissing.class,
                GameTestTerminalCraftingPlanPreview.class,
        };
    }
}
