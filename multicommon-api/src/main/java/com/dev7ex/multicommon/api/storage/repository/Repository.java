package com.dev7ex.multicommon.api.storage.repository;

import com.dev7ex.multicommon.api.storage.provider.StorageProvider;
import org.jetbrains.annotations.NotNull;

/**
 * @author Dev7ex
 * @since 16.12.2026
 */
public interface Repository {

    @NotNull
    StorageProvider<?> getStorageProvider();

}