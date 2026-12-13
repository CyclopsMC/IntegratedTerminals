package org.cyclops.integratedterminals.network.packet;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.Level;
import org.apache.commons.lang3.tuple.Triple;
import org.cyclops.cyclopscore.helper.IModHelpersNeoForge;
import org.cyclops.cyclopscore.network.CodecField;
import org.cyclops.cyclopscore.network.PacketCodec;
import org.cyclops.cyclopscore.network.PacketCodecs;
import org.cyclops.integrateddynamics.api.part.IPartContainer;
import org.cyclops.integrateddynamics.api.part.PartPos;
import org.cyclops.integrateddynamics.api.part.PartTarget;
import org.cyclops.integrateddynamics.core.helper.PartHelpers;
import org.cyclops.integrateddynamics.core.part.PartTypeBase;
import org.cyclops.integratedterminals.IntegratedTerminals;
import org.cyclops.integratedterminals.Reference;
import org.cyclops.integratedterminals.core.part.PartTypeTerminal;
import org.cyclops.integratedterminals.inventory.container.ContainerTerminalStorageBase;
import org.cyclops.integratedterminals.inventory.container.ContainerTerminalStoragePart;
import org.cyclops.integratedterminals.inventory.container.TerminalStorageState;
import org.cyclops.integratedterminals.part.PartTypeTerminalStorage;
import org.cyclops.integratedterminals.part.PartTypes;

import java.util.Optional;

/**
 * Packet for telling the server that the storage terminal gui should be opened on a specific tab.
 * @author rubensworks
 *
 */
public class TerminalStorageIngredientPartOpenPacket extends PacketCodec<TerminalStorageIngredientPartOpenPacket> {

    public static final Type<TerminalStorageIngredientPartOpenPacket> ID = new Type<>(Identifier.fromNamespaceAndPath(Reference.MOD_ID, "terminal_storage_ingredient_part_open"));
    public static final StreamCodec<RegistryFriendlyByteBuf, TerminalStorageIngredientPartOpenPacket> CODEC = getCodec(TerminalStorageIngredientPartOpenPacket::new);

    @CodecField
    private BlockPos pos;
    @CodecField
    private Direction side;
    @CodecField
    private String tabName;
    @CodecField
    private int channel;

    public TerminalStorageIngredientPartOpenPacket() {
        super(ID);
    }

    public TerminalStorageIngredientPartOpenPacket(BlockPos pos, Direction side, String tabName, int channel) {
        super(ID);
        this.pos = pos;
        this.side = side;
        this.tabName = tabName;
        this.channel = channel;
    }

    @Override
    public boolean isAsync() {
        return false;
    }

    @Override
    public void actionClient(Level world, Player player) {

    }

    @Override
    public void actionServer(Level world, ServerPlayer player) {
        openServer(world, pos, side, player, tabName, channel);
    }

    public static void openServer(Level world, BlockPos pos, Direction side, ServerPlayer player, String tabName, int channel) {
        PartPos partPos = PartPos.of(world, pos, side);
        if (!PartTypeTerminal.canInteractWith(player, partPos, PartTypes.TERMINAL_STORAGE)) {
            return;
        }

        // Create common data
        ContainerTerminalStorageBase.InitTabData initData = new ContainerTerminalStorageBase.InitTabData(tabName, channel);
        Triple<IPartContainer, PartTypeBase, PartTarget> data = PartHelpers.getContainerPartConstructionData(partPos);
        PartTypeTerminalStorage.State state = (PartTypeTerminalStorage.State) data.getLeft()
                .getPartState(data.getRight().getCenter().getSide());
        TerminalStorageState terminalStorageState = state.getPlayerStorageState(player);

        // Create temporary container provider
        MenuProvider containerProvider = new MenuProvider() {
            @Override
            public Component getDisplayName() {
                return Component.literal("");
            }

            @Override
            public AbstractContainerMenu createMenu(int id, Inventory playerInventory, Player playerEntity) {
                return new ContainerTerminalStoragePart(id, playerInventory,
                        data.getRight(), (PartTypeTerminalStorage) data.getMiddle(),
                        Optional.of(initData), terminalStorageState);
            }

            @Override
            public boolean shouldTriggerClientSideContainerClosingOnOpen() {
                return false;
            }
        };

        // Trigger gui opening
        IModHelpersNeoForge.get().getMinecraftHelpers().openMenuRegistryFriendly(player, containerProvider, packetBuffer -> {
            PacketCodecs.write(packetBuffer, partPos);
            packetBuffer.writeUtf(PartTypes.TERMINAL_STORAGE.getUniqueName().toString());

            packetBuffer.writeBoolean(true);
            initData.writeToPacketBuffer(packetBuffer);

            terminalStorageState.writeToPacketBuffer(packetBuffer);
        });
    }

    public static void send(BlockPos pos, Direction side, String tabName, int channel) {
        IntegratedTerminals._instance.getPacketHandler().sendToServer(
                new TerminalStorageIngredientPartOpenPacket(pos, side, tabName, channel));
    }

}
