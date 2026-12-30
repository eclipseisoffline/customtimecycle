package xyz.eclipseisoffline.customtimecycle.clock;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.clock.WorldClock;

public interface PeriodicClockGetter {
    DynamicCommandExceptionType ERROR_NOT_A_PERIODIC_CLOCK = new DynamicCommandExceptionType(clock -> Component.literal("Clock " + clock + " is not periodic"));

    Holder<WorldClock> getClock(CommandContext<? extends CommandSourceStack> context) throws CommandSyntaxException;

    default Holder<WorldClock> customTimeCycle$getPeriodicClock(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        Holder<WorldClock> clock = getClock(context);
        if (!getServerClockManager(context).customTimeCycle$isPeriodicClock(clock)) {
            throw ERROR_NOT_A_PERIODIC_CLOCK.create(clock.getRegisteredName());
        }
        return clock;
    }

    private static ServerClockManagerUtil getServerClockManager(CommandContext<CommandSourceStack> context) {
        return (ServerClockManagerUtil) context.getSource().getServer().clockManager();
    }
}
