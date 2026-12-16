package com.dev7ex.multicommon.api.storage.provider.sql;

import com.dev7ex.multicommon.api.storage.exception.StorageException;
import com.dev7ex.multicommon.api.storage.provider.StorageProvider;
import org.jetbrains.annotations.NotNull;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * @author Dev7ex
 * @since 16.12.2026
 */
public interface SqlStorageProvider extends StorageProvider<SqlStorageConfiguration> {

    @NotNull
    DataSource getDataSource();

    @NotNull
    default Connection getConnection() {
        try {
            return this.getDataSource().getConnection();

        } catch (final SQLException exception) {
            throw new StorageException("Failed to acquire SQL connection: " + this.key(), exception);
        }
    }

}