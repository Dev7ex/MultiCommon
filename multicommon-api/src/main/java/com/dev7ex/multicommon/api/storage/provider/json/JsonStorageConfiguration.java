package com.dev7ex.multicommon.api.storage.provider.json;

import com.dev7ex.multicommon.api.storage.provider.StorageProviderConfiguration;
import com.dev7ex.multicommon.api.storage.provider.StorageProviderKey;
import com.dev7ex.multicommon.api.storage.provider.StorageProviderType;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.experimental.Accessors;
import org.jetbrains.annotations.NotNull;

import java.nio.file.Path;
import java.util.Objects;

/**
 * @author Dev7ex
 * @since 16.12.2026
 */
@Getter(AccessLevel.PUBLIC)
@Accessors(fluent = true)
@Builder(builderClassName = "Builder", toBuilder = true)
public final class JsonStorageConfiguration implements StorageProviderConfiguration {

    private final StorageProviderKey key;
    private final Path directory;

    private final boolean prettyPrinting;
    private final boolean atomicWrites;

    private JsonStorageConfiguration(@NotNull final StorageProviderKey key,
                                     @NotNull final Path directory,
                                     final boolean prettyPrinting,
                                     final boolean atomicWrites) {

        this.key = Objects.requireNonNull(key, "key");
        this.directory = Objects.requireNonNull(directory, "directory")
                .toAbsolutePath()
                .normalize();

        this.prettyPrinting = prettyPrinting;
        this.atomicWrites = atomicWrites;

        if (this.key.type() != StorageProviderType.JSON) {
            throw new IllegalArgumentException("Invalid JSON storage provider type: " + this.key.type());
        }
    }

    public static class Builder {

        private StorageProviderKey key;
        private Path directory;

        private boolean prettyPrinting = true;
        private boolean atomicWrites = true;

    }

}