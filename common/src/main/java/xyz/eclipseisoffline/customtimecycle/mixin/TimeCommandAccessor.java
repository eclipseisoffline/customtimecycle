package xyz.eclipseisoffline.customtimecycle.mixin;

import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.commands.TimeCommand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(TimeCommand.class)
public interface TimeCommandAccessor {

    @Invoker("suggestTimeMarker")
    static SuggestionProvider<CommandSourceStack> suggestTimeMarker(final TimeCommand.ClockGetter clockGetter) {
        throw new AssertionError();
    }
}
