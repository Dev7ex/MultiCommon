package com.dev7ex.multicommon.api.storage;

import com.dev7ex.multicommon.api.storage.provider.StorageProviderKey;
import com.dev7ex.multicommon.api.storage.provider.StorageProviderRegistry;
import org.jetbrains.annotations.NotNull;

/**
 * @author Dev7ex
 * @since 16.12.2026
 */
public interface StorageManager {

    void initialize();

    void initialize(@NotNull final StorageProviderKey key);

    void shutdown();

    void shutdown(@NotNull final StorageProviderKey key);

    @NotNull
    StorageProviderRegistry getProviderRegistry();

}