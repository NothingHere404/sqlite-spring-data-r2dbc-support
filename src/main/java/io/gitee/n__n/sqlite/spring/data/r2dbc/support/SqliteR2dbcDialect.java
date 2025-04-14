package io.gitee.n__n.sqlite.spring.data.r2dbc.support;

import io.gitee.n__n.sqlite.spring.data.jdbc.support.SQLiteDialect;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.r2dbc.dialect.R2dbcDialect;
import org.springframework.data.relational.core.dialect.ArrayColumns;
import org.springframework.data.relational.core.dialect.ObjectArrayColumns;
import org.springframework.data.relational.core.sql.SqlIdentifier;
import org.springframework.data.util.Lazy;
import org.springframework.r2dbc.core.binding.BindMarkersFactory;

/**
 * <br>
 * Create by IDEA.
 *
 * @author 李会祥
 * @since 2025/4/11
 */
public final class SqliteR2dbcDialect extends SQLiteDialect implements R2dbcDialect {
    public static final R2dbcDialect INSTANCE = new SqliteR2dbcDialect();

    private static final BindMarkersFactory INDEXED = BindMarkersFactory.indexed("$", 1);

    private final Lazy<ArrayColumns> arrayColumns = Lazy
            .of(() -> new SimpleTypeArrayColumns(ObjectArrayColumns.INSTANCE, getSimpleTypeHolder()));

    @Override
    public @NotNull BindMarkersFactory getBindMarkersFactory() {
        return INDEXED;
    }

    @Override
    public @NotNull String renderForGeneratedValues(SqlIdentifier identifier) {
        return identifier.getReference();
    }

    @Override
    public @NotNull ArrayColumns getArraySupport() {
        return this.arrayColumns.get();
    }
}