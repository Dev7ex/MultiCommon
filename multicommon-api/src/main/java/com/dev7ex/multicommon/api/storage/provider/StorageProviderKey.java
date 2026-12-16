package com.dev7ex.multicommon.api.storage.provider;

import org.jetbrains.annotations.NotNull;

import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author Dev7ex
 * @since 16.12.2026
 */
public record StorageProviderKey(@NotNull StorageProviderType type, @NotNull String identifier) {

    private static final Pattern IDENTIFIER_PATTERN = Pattern.compile("[a-z0-9_-]+");
    private static final Pattern KEY_PATTERN = Pattern.compile("(?<type>[a-zA-Z0-9_-]+):(?<identifier>[a-zA-Z0-9_-]+)");

    public StorageProviderKey {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(identifier, "identifier");

        identifier = identifier.trim().toLowerCase(Locale.ROOT);

        if (!StorageProviderKey.IDENTIFIER_PATTERN.matcher(identifier).matches()) {
            throw new IllegalArgumentException("Invalid storage provider identifier: " + identifier);
        }
    }

    @NotNull
    public static StorageProviderKey of(@NotNull final StorageProviderType type, @NotNull final String identifier) {
        return new StorageProviderKey(type, identifier);
    }

    @NotNull
    public static Optional<StorageProviderKey> tryCreate(@NotNull final String value) {
        final Matcher matcher = StorageProviderKey.KEY_PATTERN.matcher(value.trim());

        if (!matcher.matches()) {
            return Optional.empty();
        }

        return StorageProviderType.find(matcher.group("type"))
                .map(type -> StorageProviderKey.of(type, matcher.group("identifier")));
    }

    @Override
    @NotNull
    public String toString() {
        return this.type.key() + ":" + this.identifier;
    }

}