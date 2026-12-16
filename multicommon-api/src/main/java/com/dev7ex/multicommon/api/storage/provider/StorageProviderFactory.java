package com.dev7ex.multicommon.api.storage.provider;

import org.jetbrains.annotations.NotNull;

/**
 * @author Dev7ex
 * @since 16.12.2026
 */
@FunctionalInterface
public interface StorageProviderFactory<C extends StorageProviderConfiguration, P extends StorageProvider<C>> {

    @NotNull
    P create(@NotNull final C configuration);

}