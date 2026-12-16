package com.dev7ex.multicommon.api.storage.provider;

import org.jetbrains.annotations.NotNull;

/**
 * @author Dev7ex
 * @since 16.12.2026
 */
public interface StorageProvider<C extends StorageProviderConfiguration> {

    void initialize();

    void shutdown();

    @NotNull
    C configuration();

    @NotNull
    StorageProviderState state();

    @NotNull
    default StorageProviderKey key() {
        return this.configuration().key();
    }

    @NotNull
    default StorageProviderType type() {
        return this.key().type();
    }

    default boolean isInitialized() {
        return this.state().isInitialized();
    }

}