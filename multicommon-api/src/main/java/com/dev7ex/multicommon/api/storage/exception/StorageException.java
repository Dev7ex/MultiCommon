package com.dev7ex.multicommon.api.storage.exception;

import org.jetbrains.annotations.NotNull;

import java.io.Serial;

/**
 * @author Dev7ex
 * @since 15.12.2026
 */
public class StorageException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    public StorageException(@NotNull final String message) {
        super(message);
    }

    public StorageException(@NotNull final String message, @NotNull final Throwable cause) {
        super(message, cause);
    }

    public StorageException(@NotNull final Throwable cause) {
        super(cause);
    }

}