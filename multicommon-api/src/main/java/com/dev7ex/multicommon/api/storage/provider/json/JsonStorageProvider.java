package com.dev7ex.multicommon.api.storage.provider.json;

import com.dev7ex.multicommon.api.storage.exception.StorageException;
import com.dev7ex.multicommon.api.storage.provider.StorageProvider;
import org.jetbrains.annotations.NotNull;

import java.nio.file.Path;

/**
 * @author Dev7ex
 * @since 16.12.2026
 */
public interface JsonStorageProvider extends StorageProvider<JsonStorageConfiguration> {

    @NotNull
    default Path directory() {
        return this.configuration().directory();
    }

    @NotNull
    default Path resolve(@NotNull final String path) {
        if (!this.isInitialized()) {
            throw new StorageException("Storage provider is not initialized: " + this.key());
        }

        final Path relativePath = Path.of(path);

        if (relativePath.isAbsolute()) {
            throw new IllegalArgumentException("Absolute paths are not supported");
        }

        final Path resolvedPath = this.directory()
                .resolve(relativePath)
                .normalize();

        if (!resolvedPath.startsWith(this.directory()) || resolvedPath.equals(this.directory())) {
            throw new IllegalArgumentException("Invalid storage path: " + path);
        }

        return resolvedPath;
    }

}