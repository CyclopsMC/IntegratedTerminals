package org.cyclops.integratedterminals.core.helper;

import net.minecraft.core.HolderGetter;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.function.Consumer;
import java.util.function.Function;

/**
 * Value IO helpers that accept the {@link HolderGetter.Provider} exposed by registry-friendly buffers.
 */
public class ValueIOHelpers {

    public static CompoundTag valueOutputToNbt(Consumer<ValueOutput> valueOutputConsumer, HolderGetter.Provider lookupProvider) {
        TagValueOutput valueOutput = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, lookupProvider);
        valueOutputConsumer.accept(valueOutput);
        return valueOutput.buildResult();
    }

    public static <T> T valueInputFromNbt(CompoundTag tag, HolderGetter.Provider lookupProvider, Function<ValueInput, T> valueInputConsumer) {
        return valueInputConsumer.apply(TagValueInput.create(ProblemReporter.DISCARDING, lookupProvider, tag));
    }

}
