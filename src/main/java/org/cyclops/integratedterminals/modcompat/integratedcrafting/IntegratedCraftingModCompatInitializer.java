package org.cyclops.integratedterminals.modcompat.integratedcrafting;

import net.neoforged.neoforge.event.RegisterGameTestsEvent;
import org.cyclops.cyclopscore.modcompat.ICompatInitializer;
import org.cyclops.integratedterminals.IntegratedTerminals;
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
    public void initialize() {
        TerminalStorageTabIngredientCraftingHandlerCraftingNetwork handler = TerminalStorageTabIngredientCraftingHandlers.REGISTRY.register(
                new TerminalStorageTabIngredientCraftingHandlerCraftingNetwork());
        CraftingJobFinishedToastListener.register();
        CraftingJobFinishedEventForwarder.register(handler);
        IntegratedTerminals._instance.getModEventBus().addListener(this::registerGameTests);
    }

    protected void registerGameTests(RegisterGameTestsEvent event) {
        event.register(GameTestCraftingJobIndication.class);
        event.register(GameTestCraftingJobNotify.class);
        event.register(GameTestTerminalCraftingJobFinishedEvent.class);
        event.register(GameTestTerminalCraftingOptionMachines.class);
        event.register(GameTestTerminalCraftingPlanMissing.class);
        event.register(GameTestTerminalCraftingPlanPreview.class);
    }
}
