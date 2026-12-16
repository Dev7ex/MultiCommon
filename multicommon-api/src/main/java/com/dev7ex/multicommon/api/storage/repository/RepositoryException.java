package com.dev7ex.multicommon.api.storage.repository;

import com.dev7ex.multicommon.api.storage.exception.StorageException;
import org.jetbrains.annotations.NotNull;

import java.io.Serial;

/**
 * @author Dev7ex
 * @since 16.12.2026
 */
public class RepositoryException extends StorageException {

    @Serial
    private static final long serialVersionUID = 1L;

    public RepositoryException(@NotNull final String message) {
        super(message);
    }

    public RepositoryException(@NotNull final String message, @NotNull final Throwable cause) {
        super(message, cause);
    }

    public RepositoryException(@NotNull final Throwable cause) {
        super(cause);
    }

}