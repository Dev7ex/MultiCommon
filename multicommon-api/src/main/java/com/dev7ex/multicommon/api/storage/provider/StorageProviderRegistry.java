package com.dev7ex.multicommon.api.storage.provider;

import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Optional;

/**
 * @author Dev7ex
 * @since 16.12.2026
 */
public interface StorageProviderRegistry {

    void register(@NotNull final StorageProvider<?> provider);

    void unregister(@NotNull final StorageProviderKey key);

    void unregisterAll();

    boolean isRegistered(@NotNull final StorageProviderKey key);

    @NotNull
    Optional<StorageProvider<?>> find(@NotNull final StorageProviderKey key);

    @NotNull
    default <P extends StorageProvider<?>> Optional<P> find(@NotNull final StorageProviderKey key, @NotNull final Class<P> providerClass) {
        return this.find(key)
                .filter(providerClass::isInstance)
                .map(providerClass::cast);
    }

    @NotNull
    default Collection<StorageProvider<?>> findAll(@NotNull final StorageProviderType type) {
        return this.getProviders().stream()
                .filter(provider -> provider.type() == type)
                .toList();
    }

    @NotNull
    Collection<StorageProvider<?>> getProviders();

}