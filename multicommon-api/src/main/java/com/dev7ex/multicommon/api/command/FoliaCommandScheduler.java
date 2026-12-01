package com.dev7ex.multicommon.api.command;

import org.bukkit.Bukkit;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ProxiedCommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

/**
 * @author MGG
 * @since 26.11.2026
 */
final class FoliaCommandScheduler {

    private FoliaCommandScheduler() {
        throw new UnsupportedOperationException("Utility class");
    }

    static boolean isOwningThread(@NotNull final CommandSender commandSender) {
        final CommandSender target = FoliaCommandScheduler.unwrap(commandSender);

        if (target instanceof final Entity entity) {
            return Bukkit.isOwnedByCurrentRegion(entity);
        }
        if (target instanceof final BlockCommandSender blockSender) {
            return Bukkit.isOwnedByCurrentRegion(blockSender.getBlock().getLocation());
        }
        return Bukkit.isGlobalTickThread();
    }

    static void execute(@NotNull final Plugin plugin, @NotNull final CommandSender commandSender, @NotNull final Runnable runnable) {
        final CommandSender target = FoliaCommandScheduler.unwrap(commandSender);

        if (target instanceof final Entity entity) {
            entity.getScheduler().run(plugin, task -> runnable.run(), null);
            return;
        }
        if (target instanceof final BlockCommandSender blockSender) {
            Bukkit.getRegionScheduler().execute(plugin, blockSender.getBlock().getLocation(), runnable);
            return;
        }
        Bukkit.getGlobalRegionScheduler().execute(plugin, runnable);
    }

    private static @NotNull CommandSender unwrap(@NotNull final CommandSender commandSender) {
        CommandSender target = commandSender;

        while (target instanceof final ProxiedCommandSender proxied) {
            target = proxied.getCallee();
        }
        return target;
    }

}
