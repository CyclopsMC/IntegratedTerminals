package org.cyclops.integratedterminals.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.GameType;
import org.cyclops.cyclopscore.gametest.GameTest;
import org.cyclops.integrateddynamics.api.part.PartPos;
import org.cyclops.integrateddynamics.api.part.PartTarget;
import org.cyclops.integratedterminals.Reference;
import org.cyclops.integratedterminals.core.client.gui.CraftingJobGuiData;
import org.cyclops.integratedterminals.inventory.container.ContainerTerminalCraftingJobsPlan;
import org.cyclops.integratedterminals.modcompat.integratedcrafting.TerminalStorageTabIngredientCraftingHandlerCraftingNetwork;
import org.cyclops.integratedterminals.part.PartTypes;

import java.util.Optional;

/**
 * Game tests for the crafting jobs plan container.
 * @author rubensworks
 */
public class GameTestTerminalCraftingJobsPlan {

    public static final BlockPos POS = BlockPos.ZERO.offset(2, 0, 2);

    /**
     * The server sends empty plans once a job is finished, which must clear the plans instead of crashing.
     */
    @GameTest(template = Reference.MOD_ID + ":empty10")
    public void testCraftingJobsPlanEmptyUpdate(GameTestHelper helper) {
        BlockPos pos = helper.absolutePos(POS);
        PartTarget target = PartTarget.fromCenter(PartPos.of(helper.getLevel(), pos, Direction.NORTH));
        ContainerTerminalCraftingJobsPlan container = new ContainerTerminalCraftingJobsPlan(1,
                helper.makeMockPlayer(GameType.SURVIVAL).getInventory(), target, Optional.empty(),
                PartTypes.TERMINAL_CRAFTING_JOB,
                new CraftingJobGuiData(pos, Direction.NORTH, 0, new TerminalStorageTabIngredientCraftingHandlerCraftingNetwork(), 0));

        container.onUpdate(container.getCraftingPlanNotifierId(), new CompoundTag());
        container.onUpdate(container.getCraftingPlanFlatNotifierId(), new CompoundTag());

        helper.assertTrue(container.getCraftingPlan().isEmpty(), "Crafting plan must be empty");
        helper.assertTrue(container.getCraftingPlanFlat().isEmpty(), "Flat crafting plan must be empty");
        helper.succeed();
    }

}
