package com.dev7ex.multicommon.api.storage.provider;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.Optional;

/**
 * @author Dev7ex
 * @since 16.12.2026
 */
@Getter(AccessLevel.PUBLIC)
@Accessors(fluent = true)
@RequiredArgsConstructor
public enum StorageProviderType {

    SQLITE("sqlite"),
    MYSQL("mysql"),
    MARIADB("mariadb"),
    POSTGRESQL("postgresql"),
    JSON("json"),
    MONGODB("mongodb");

    private final String key;

    public boolean isSql() {
        return switch (this) {
            case SQLITE, MYSQL, MARIADB, POSTGRESQL -> true;
            default -> false;
        };
    }

    @NotNull
    public static Optional<StorageProviderType> find(@NotNull final String key) {
        return Arrays.stream(StorageProviderType.values())
                .filter(type -> type.key().equalsIgnoreCase(key))
                .findFirst();
    }

}