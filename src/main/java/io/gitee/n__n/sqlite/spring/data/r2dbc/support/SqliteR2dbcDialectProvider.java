package io.gitee.n__n.sqlite.spring.data.r2dbc.support;

import io.r2dbc.spi.ConnectionFactory;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.r2dbc.dialect.DialectResolver;
import org.springframework.data.r2dbc.dialect.R2dbcDialect;

import java.util.Locale;
import java.util.Optional;

/**
 * SQLite Database Dialect Provider。
 * <br></br>
 * Create by IDEA.
 *
 * @author 李会祥
 * @date 2025/2/21
 */
public final class SqliteR2dbcDialectProvider implements DialectResolver.R2dbcDialectProvider {

    /**
     * Detects the sqlite dialect from the connection metadata.
     *
     * @param connection The connection to use for detecting the dialect.
     * @return The detected dialect, or null if the connection does not belong to a sqlite database.
     */
    private R2dbcDialect getSqliteDialect(ConnectionFactory connection) {
        var metaData = connection.getMetadata();
        var name = metaData.getName().toLowerCase(Locale.ROOT);
        if (name.contains("sqlite")) {
            return SqliteR2dbcDialect.INSTANCE;
        }
        return null;
    }

    @Override
    public @NotNull Optional<R2dbcDialect> getDialect(@NotNull ConnectionFactory connectionFactory) {
        return Optional.ofNullable(this.getSqliteDialect(connectionFactory));
    }
}