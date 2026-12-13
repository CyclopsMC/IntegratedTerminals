package org.cyclops.integratedterminals;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.NewRegistryEvent;
import org.apache.logging.log4j.Level;
import org.cyclops.cyclopscore.config.ConfigHandlerCommon;
import org.cyclops.cyclopscore.infobook.IInfoBookRegistry;
import org.cyclops.cyclopscore.init.ModBaseNeoForge;
import org.cyclops.cyclopscore.modcompat.ModCompatLoader;
import org.cyclops.cyclopscore.proxy.IClientProxy;
import org.cyclops.cyclopscore.proxy.ICommonProxy;
import org.cyclops.integrateddynamics.IntegratedDynamics;
import org.cyclops.integrateddynamics.core.event.IntegratedDynamicsSetupEvent;
import org.cyclops.integrateddynamics.infobook.OnTheDynamicsOfIntegrationBook;
import org.cyclops.integratedterminals.api.terminalstorage.ITerminalStorageTabRegistry;
import org.cyclops.integratedterminals.api.terminalstorage.crafting.ITerminalStorageTabIngredientCraftingHandlerRegistry;
import org.cyclops.integratedterminals.api.terminalstorage.location.ITerminalStorageLocationRegistry;
import org.cyclops.integratedterminals.advancement.criterion.TerminalStorageEnderUpgradedTriggerConfig;
import org.cyclops.integratedterminals.block.BlockChorusGlassConfig;
import org.cyclops.integratedterminals.block.BlockMenrilGlassConfig;
import org.cyclops.integratedterminals.capability.ingredient.TerminalIngredientComponentCapabilities;
import org.cyclops.integratedterminals.component.DataComponentEnderUpgradedConfig;
import org.cyclops.integratedterminals.component.DataComponentTerminalStorageInventoriesConfig;
import org.cyclops.integratedterminals.component.DataComponentTerminalStorageStateConfig;
import org.cyclops.integratedterminals.core.terminalstorage.TerminalStorageTabRegistry;
import org.cyclops.integratedterminals.core.terminalstorage.TerminalStorageTabs;
import org.cyclops.integratedterminals.core.terminalstorage.crafting.TerminalStorageTabIngredientCraftingHandlerRegistry;
import org.cyclops.integratedterminals.core.terminalstorage.crafting.TerminalStorageTabIngredientCraftingHandlers;
import org.cyclops.integratedterminals.core.terminalstorage.location.TerminalStorageLocationRegistry;
import org.cyclops.integratedterminals.core.terminalstorage.location.TerminalStorageLocations;
import org.cyclops.integratedterminals.gametest.GameTestAdvancementsIntegratedTerminals;
import org.cyclops.integratedterminals.gametest.GameTestCraftingJobIndication;
import org.cyclops.integratedterminals.gametest.GameTestCraftingJobNotify;
import org.cyclops.integratedterminals.gametest.GameTestCraftingPlanWorkerPool;
import org.cyclops.integratedterminals.gametest.GameTestIngredientQueryMatchers;
import org.cyclops.integratedterminals.gametest.GameTestPendingCraftingJobOutputs;
import org.cyclops.integratedterminals.gametest.GameTestTerminalCraftingJobFinishedEvent;
import org.cyclops.integratedterminals.gametest.GameTestTerminalCraftingJobsPlan;
import org.cyclops.integratedterminals.gametest.GameTestTerminalCraftingOptionIntegratedTerminals;
import org.cyclops.integratedterminals.gametest.GameTestTerminalCraftingOptionMachines;
import org.cyclops.integratedterminals.gametest.GameTestTerminalCraftingPlanMissing;
import org.cyclops.integratedterminals.gametest.GameTestTerminalCraftingPlanPreview;
import org.cyclops.integratedterminals.gametest.GameTestTerminalStorageChannels;
import org.cyclops.integratedterminals.gametest.GameTestTerminalStorageClickPredictions;
import org.cyclops.integratedterminals.gametest.GameTestTerminalStorageEnderChest;
import org.cyclops.integratedterminals.gametest.GameTestTerminalStorageIngredientPredictions;
import org.cyclops.integratedterminals.inventory.container.*;
import org.cyclops.integratedterminals.item.ItemTerminalStoragePortableConfig;
import org.cyclops.integratedterminals.modcompat.integratedcrafting.IntegratedCraftingModCompat;
import org.cyclops.integratedterminals.part.PartTypes;
import org.cyclops.integratedterminals.recipe.RecipeTerminalStoragePortableEnderUpgradeConfig;
import org.cyclops.integratedterminals.proxy.ClientProxy;
import org.cyclops.integratedterminals.proxy.CommonProxy;

/**
 * The main mod class of this mod.
 * @author rubensworks (aka kroeserr)
 *
 */
@Mod(Reference.MOD_ID)
public class IntegratedTerminals extends ModBaseNeoForge<IntegratedTerminals> {

    public static IntegratedTerminals _instance;

    public IntegratedTerminals(IEventBus modEventBus) {
        super(Reference.MOD_ID, (instance) -> _instance = instance, modEventBus);

        // Registries
        getRegistryManager().addRegistry(ITerminalStorageTabRegistry.class, new TerminalStorageTabRegistry());
        getRegistryManager().addRegistry(ITerminalStorageTabIngredientCraftingHandlerRegistry.class, TerminalStorageTabIngredientCraftingHandlerRegistry.getInstance());
        getRegistryManager().addRegistry(ITerminalStorageLocationRegistry.class, new TerminalStorageLocationRegistry());

        modEventBus.addListener(this::onRegistriesCreate);
        modEventBus.addListener(this::onSetup);
        TerminalStorageTabs.load();
        TerminalStorageTabIngredientCraftingHandlers.load();
        TerminalStorageLocations.load();
    }

    public void onRegistriesCreate(NewRegistryEvent event) {
        PartTypes.load();
        TerminalIngredientComponentCapabilities.load();
    }

    @Override
    protected void loadModCompats(ModCompatLoader modCompatLoader) {
        super.loadModCompats(modCompatLoader);

        // Mod compats
        modCompatLoader.addModCompat(new IntegratedCraftingModCompat());
    }

    @Override
    protected void setup(FMLCommonSetupEvent event) {
        super.setup(event);
    }

    protected void onSetup(IntegratedDynamicsSetupEvent event) {
        // Initialize info book
        IntegratedDynamics._instance.getRegistryManager().getRegistry(IInfoBookRegistry.class)
                .registerSection(this,
                        OnTheDynamicsOfIntegrationBook.getInstance(), "info_book.integrateddynamics.manual",
                        "/data/" + Reference.MOD_ID + "/info/terminals_info.xml");
        IntegratedDynamics._instance.getRegistryManager().getRegistry(IInfoBookRegistry.class)
                .registerSection(this,
                        OnTheDynamicsOfIntegrationBook.getInstance(), "info_book.integrateddynamics.tutorials",
                        "/data/" + Reference.MOD_ID + "/info/terminals_tutorials.xml");
    }

    @Override
    protected CreativeModeTab.Builder constructDefaultCreativeModeTab(CreativeModeTab.Builder builder) {
        return super.constructDefaultCreativeModeTab(builder)
                .icon(() -> new ItemStack(RegistryEntries.ITEM_PART_TERMINAL_STORAGE));
    }

    @Override
    public void onConfigsRegister(ConfigHandlerCommon configHandler) {
        super.onConfigsRegister(configHandler);

        configHandler.addConfigurable(new GeneralConfig());

        configHandler.addConfigurable(new BlockMenrilGlassConfig());
        configHandler.addConfigurable(new BlockChorusGlassConfig());

        configHandler.addConfigurable(new ItemTerminalStoragePortableConfig());

        configHandler.addConfigurable(new ContainerTerminalCraftingJobsConfig());
        configHandler.addConfigurable(new ContainerTerminalCraftingJobsPlanConfig());
        configHandler.addConfigurable(new ContainerTerminalStoragePartConfig());
        configHandler.addConfigurable(new ContainerTerminalStorageCraftingOptionAmountPartConfig());
        configHandler.addConfigurable(new ContainerTerminalStorageCraftingPlanPartConfig());
        configHandler.addConfigurable(new ContainerTerminalStorageItemConfig());
        configHandler.addConfigurable(new ContainerTerminalStorageCraftingOptionAmountItemConfig());
        configHandler.addConfigurable(new ContainerTerminalStorageCraftingPlanItemConfig());

        configHandler.addConfigurable(new DataComponentTerminalStorageInventoriesConfig());
        configHandler.addConfigurable(new DataComponentTerminalStorageStateConfig());
        configHandler.addConfigurable(new DataComponentEnderUpgradedConfig());

        configHandler.addConfigurable(new RecipeTerminalStoragePortableEnderUpgradeConfig());

        configHandler.addConfigurable(new TerminalStorageEnderUpgradedTriggerConfig());
    }

    @Override
    protected IClientProxy constructClientProxy() {
        return new ClientProxy();
    }

    @Override
    protected ICommonProxy constructCommonProxy() {
        return new CommonProxy();
    }

    @Override
    public Class<?>[] getGameTestClasses() {
        return new Class<?>[]{
                GameTestAdvancementsIntegratedTerminals.class,
                GameTestCraftingJobIndication.class,
                GameTestCraftingJobNotify.class,
                GameTestCraftingPlanWorkerPool.class,
                GameTestIngredientQueryMatchers.class,
                GameTestPendingCraftingJobOutputs.class,
                GameTestTerminalCraftingJobFinishedEvent.class,
                GameTestTerminalCraftingJobsPlan.class,
                GameTestTerminalCraftingOptionIntegratedTerminals.class,
                GameTestTerminalCraftingOptionMachines.class,
                GameTestTerminalCraftingPlanMissing.class,
                GameTestTerminalCraftingPlanPreview.class,
                GameTestTerminalStorageChannels.class,
                GameTestTerminalStorageClickPredictions.class,
                GameTestTerminalStorageEnderChest.class,
                GameTestTerminalStorageIngredientPredictions.class,
        };
    }

    /**
     * Log a new info message for this mod.
     * @param message The message to show.
     */
    public static void clog(String message) {
        clog(Level.INFO, message);
    }

    /**
     * Log a new message of the given level for this mod.
     * @param level The level in which the message must be shown.
     * @param message The message to show.
     */
    public static void clog(Level level, String message) {
        IntegratedTerminals._instance.getLoggerHelper().log(level, message);
    }

}
