package org.cyclops.integratedterminals.core.terminalstorage.button;

import net.minecraft.nbt.CompoundTag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * @author rubensworks
 */
public class TestTerminalButtonFilterCraftingFilterType {

    @Test
    public void testWriteReadRoundTrip() {
        for (TerminalButtonFilterCrafting.FilterType filterType : TerminalButtonFilterCrafting.FilterType.values()) {
            CompoundTag tag = new CompoundTag();
            filterType.write(tag);
            assertEquals(filterType, TerminalButtonFilterCrafting.FilterType.read(tag));
        }
    }

    @Test
    public void testWriteOnlyStoresName() {
        CompoundTag tag = new CompoundTag();
        TerminalButtonFilterCrafting.FilterType.CRAFTABLE.write(tag);
        assertEquals(1, tag.size());
        assertFalse(tag.contains("active"));
    }

    @Test
    public void testReadEmptyIsDefault() {
        assertEquals(TerminalButtonFilterCrafting.FilterType.getDefault(), TerminalButtonFilterCrafting.FilterType.read(new CompoundTag()));
    }

    @Test
    public void testReadLegacyOrdinalIsDefault() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("active", 2);
        assertEquals(TerminalButtonFilterCrafting.FilterType.getDefault(), TerminalButtonFilterCrafting.FilterType.read(tag));
    }

    @Test
    public void testReadUnknownNameIsDefault() {
        CompoundTag tag = new CompoundTag();
        tag.putString("activeName", "UNKNOWN");
        assertEquals(TerminalButtonFilterCrafting.FilterType.getDefault(), TerminalButtonFilterCrafting.FilterType.read(tag));
    }

}
