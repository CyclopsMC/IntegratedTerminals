package org.cyclops.integratedterminals.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.RedstoneLampBlock;
import net.minecraft.world.level.block.RepeaterBlock;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import org.cyclops.integratedterminals.Reference;

/**
 * Game tests for the vanilla-like glass behaviour of menril and chorus glass.
 * @author rubensworks
 */
@GameTestHolder(Reference.MOD_ID)
@PrefixGameTestTemplate(false)
public class GameTestGlass {

    public static final String TEMPLATE_EMPTY = "empty10";
    public static final BlockPos POS = BlockPos.ZERO.offset(4, 2, 4);

    protected Block block(String name) {
        return BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, name));
    }

    // Glowstone inside a stone shell, with the glass as the only opening
    protected void assertLightPassesThrough(GameTestHelper helper, Block glass) {
        for (BlockPos pos : BlockPos.betweenClosed(POS.offset(-1, -1, -1), POS.offset(1, 1, 1))) {
            helper.setBlock(pos, Blocks.STONE);
        }
        helper.setBlock(POS, Blocks.GLOWSTONE);
        helper.setBlock(POS.east(), glass);

        helper.succeedWhen(() -> helper.assertValueEqual(
                helper.getLevel().getBrightness(LightLayer.BLOCK, helper.absolutePos(POS.east(2))), 13,
                "Block light behind " + glass.getName().getString()));
    }

    @GameTest(template = TEMPLATE_EMPTY, timeoutTicks = 100)
    public void testMenrilGlassLetsLightThrough(GameTestHelper helper) {
        assertLightPassesThrough(helper, block("menril_glass"));
    }

    @GameTest(template = TEMPLATE_EMPTY, timeoutTicks = 100)
    public void testChorusGlassLetsLightThrough(GameTestHelper helper) {
        assertLightPassesThrough(helper, block("chorus_glass"));
    }

    @GameTest(template = TEMPLATE_EMPTY, timeoutTicks = 100)
    public void testMenrilGlassDoesNotSuffocate(GameTestHelper helper) {
        for (BlockPos pos : BlockPos.betweenClosed(POS.offset(-1, -1, -1), POS.offset(1, 2, 1))) {
            helper.setBlock(pos, block("menril_glass"));
        }
        Pig pig = helper.spawnWithNoFreeWill(EntityType.PIG, POS);

        helper.runAfterDelay(40, () -> {
            helper.assertFalse(pig.isInWall(), "Pig is in a wall of menril glass");
            helper.assertFalse(helper.getBlockState(POS).isViewBlocking(helper.getLevel(), helper.absolutePos(POS)), "Menril glass is view blocking");
            helper.assertValueEqual(pig.getHealth(), pig.getMaxHealth(), "Pig health inside menril glass");
            helper.succeed();
        });
    }

    @GameTest(template = TEMPLATE_EMPTY, timeoutTicks = 100)
    public void testMenrilGlassDoesNotConductRedstone(GameTestHelper helper) {
        helper.setBlock(POS.east(), block("menril_glass"));
        helper.setBlock(POS.east(2), Blocks.REDSTONE_LAMP);
        helper.setBlock(POS.below(), Blocks.STONE);
        helper.setBlock(POS, Blocks.REPEATER.defaultBlockState().setValue(RepeaterBlock.FACING, Direction.WEST));
        helper.setBlock(POS.west(), Blocks.REDSTONE_BLOCK);

        helper.runAfterDelay(20, () -> {
            helper.assertBlockProperty(POS, RepeaterBlock.POWERED, true);
            helper.assertBlockProperty(POS.east(2), RedstoneLampBlock.LIT, false);
            helper.succeed();
        });
    }

    @GameTest(template = TEMPLATE_EMPTY, timeoutTicks = 100)
    public void testMenrilGlassSpawnRules(GameTestHelper helper) {
        helper.setBlock(POS, block("menril_glass"));
        BlockPos spawnPos = helper.absolutePos(POS.above());

        helper.assertFalse(SpawnPlacements.isSpawnPositionOk(EntityType.ZOMBIE, helper.getLevel(), spawnPos), "Zombies can spawn on menril glass");
        helper.succeed();
    }

    protected void assertNoteBlockInstrument(GameTestHelper helper, Block glass) {
        helper.setBlock(POS, glass);

        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        ItemStack itemStack = new ItemStack(Items.NOTE_BLOCK);
        player.setItemInHand(InteractionHand.MAIN_HAND, itemStack);
        helper.placeAt(player, itemStack, POS, Direction.UP);

        helper.assertBlockProperty(POS.above(), NoteBlock.INSTRUMENT, NoteBlockInstrument.HAT);
        helper.succeed();
    }

    @GameTest(template = TEMPLATE_EMPTY, timeoutTicks = 100)
    public void testMenrilGlassNoteBlockInstrument(GameTestHelper helper) {
        assertNoteBlockInstrument(helper, block("menril_glass"));
    }

    @GameTest(template = TEMPLATE_EMPTY, timeoutTicks = 100)
    public void testChorusGlassNoteBlockInstrument(GameTestHelper helper) {
        assertNoteBlockInstrument(helper, block("chorus_glass"));
    }

}
