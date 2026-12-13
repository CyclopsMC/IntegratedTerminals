package org.cyclops.integratedterminals.modcompat.integratedcrafting;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * @author rubensworks
 */
public class TestTerminalCraftingOptionRecipeDefinition {

    @Test
    public void testDurationIsRemembered() {
        assertEquals(200, new TerminalCraftingOptionRecipeDefinition<>(null, null, 200).getEstimatedTickDuration());
    }

}
