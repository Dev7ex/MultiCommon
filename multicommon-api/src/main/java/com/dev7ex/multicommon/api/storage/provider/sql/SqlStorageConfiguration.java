package com.dev7ex.multicommon.api.storage.provider.sql;

import com.dev7ex.multicommon.api.storage.provider.StorageProviderConfiguration;
import com.dev7ex.multicommon.api.storage.provider.StorageProviderKey;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.experimental.Accessors;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.time.Duration;
import java.util.Objects;

/**
 * @author Dev7ex
 * @since 16.12.2026
 */
@Getter(AccessLevel.PUBLIC)
@Accessors(fluent = true)
@Builder(builderClassName = "Builder", toBuilder = true)
public final class SqlStorageConfiguration implements StorageProviderConfiguration {

    private final StorageProviderKey key;

    private final String jdbcUrl;
    private final String username;
    private final String password;

    private final int minimumIdle;
    private final int maximumPoolSize;

    private final Duration connectionTimeout;
    private final Duration idleTimeout;
    private final Duration maximumLifetime;

    private SqlStorageConfiguration(@NotNull final StorageProviderKey key,
                                    @NotNull final String jdbcUrl,
                                    @Nullable final String username,
                                    @Nullable final String password,
                                    final int minimumIdle,
                                    final int maximumPoolSize,
                                    @NotNull final Duration connectionTimeout,
                                    @NotNull final Duration idleTimeout,
                                    @NotNull final Duration maximumLifetime) {

        this.key = Objects.requireNonNull(key, "key");

        this.jdbcUrl = Objects.requireNonNull(jdbcUrl, "jdbcUrl");
        this.username = username;
        this.password = password;

        this.minimumIdle = minimumIdle;
        this.maximumPoolSize = maximumPoolSize;

        this.connectionTimeout = Objects.requireNonNull(connectionTimeout, "connectionTimeout");
        this.idleTimeout = Objects.requireNonNull(idleTimeout, "idleTimeout");
        this.maximumLifetime = Objects.requireNonNull(maximumLifetime, "maximumLifetime");

        this.validate();
    }

    private void validate() {
        if (!this.key.type().isSql()) {
            throw new IllegalArgumentException("Invalid SQL storage provider type: " + this.key.type());
        }

        if (!this.jdbcUrl.startsWith("jdbc:" + this.key.type().key() + ":")) {
            throw new IllegalArgumentException("JDBC URL does not match storage provider type");
        }

        if (this.maximumPoolSize < 1) {
            throw new IllegalArgumentException("Maximum pool size must be positive");
        }

        if ((this.minimumIdle < 0) || (this.minimumIdle > this.maximumPoolSize)) {
            throw new IllegalArgumentException("Invalid minimum idle connections");
        }

        if (this.connectionTimeout.compareTo(Duration.ofMillis(250)) < 0) {
            throw new IllegalArgumentException("Connection timeout must be at least 250 milliseconds");
        }

        if (this.idleTimeout.isNegative()
                || (!this.idleTimeout.isZero() && this.idleTimeout.compareTo(Duration.ofSeconds(10)) < 0)) {
            throw new IllegalArgumentException("Invalid idle timeout");
        }

        if (this.maximumLifetime.isNegative()
                || (!this.maximumLifetime.isZero() && this.maximumLifetime.compareTo(Duration.ofSeconds(30)) < 0)) {
            throw new IllegalArgumentException("Invalid maximum lifetime");
        }
    }

    public static class Builder {

        private StorageProviderKey key;

        private String jdbcUrl;
        private String username;
        private String password;

        private int minimumIdle = 1;
        private int maximumPoolSize = 10;

        private Duration connectionTimeout = Duration.ofSeconds(30);
        private Duration idleTimeout = Duration.ofMinutes(10);
        private Duration maximumLifetime = Duration.ofMinutes(30);

        @Override
        public String toString() {
            return "SqlStorageConfiguration.Builder[key=" + this.key + "]";
        }

    }

}