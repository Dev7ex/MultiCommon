package com.dev7ex.multicommon.api.storage.provider;

/**
 * @author Dev7ex
 * @since 16.12.2026
 */
public enum StorageProviderState {

    UNINITIALIZED,
    INITIALIZING,
    INITIALIZED,
    SHUTTING_DOWN,
    SHUTDOWN,
    FAILED;

    public boolean isInitialized() {
        return this == StorageProviderState.INITIALIZED;
    }

    public boolean isTransitioning() {
        return (this == StorageProviderState.INITIALIZING)
                || (this == StorageProviderState.SHUTTING_DOWN);
    }

}