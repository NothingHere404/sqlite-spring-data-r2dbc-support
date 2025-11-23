package io.gitee.n__n.sqlite.spring.data.r2dbc.support;

import io.r2dbc.spi.*;
import io.r2dbc.spi.Readable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.data.convert.CustomConversions;
import org.springframework.data.mapping.context.MappingContext;
import org.springframework.data.r2dbc.convert.MappingR2dbcConverter;
import org.springframework.data.relational.core.mapping.RelationalPersistentEntity;
import org.springframework.data.relational.core.mapping.RelationalPersistentProperty;
import org.springframework.data.relational.domain.RowDocument;

/**
 * <br>
 * Create by IDEA.
 *
 * @author 李会祥
 * @since 2025/4/14
 */
public class SqliteMappingR2dbcConverter extends MappingR2dbcConverter {
    public SqliteMappingR2dbcConverter(MappingContext<? extends RelationalPersistentEntity<?>, ? extends RelationalPersistentProperty> context) {
        super(context);
    }

    public SqliteMappingR2dbcConverter(MappingContext<? extends RelationalPersistentEntity<?>, ? extends RelationalPersistentProperty> context, CustomConversions conversions) {
        super(context, conversions);
    }

    private static void captureRowValues(Readable row, @Nullable Iterable<? extends ReadableMetadata> metadata,
                                         RowDocument document, RelationalPersistentEntity<?> persistentEntity) {

        for (RelationalPersistentProperty property : persistentEntity) {

            String identifier = property.getColumnName().getReference();

            if (property.isEntity() || (metadata != null && !containsColumn(metadata, identifier))) {
                continue;
            }

            Object value;
            Class<?> propertyType = property.getType();

            if (propertyType.equals(Clob.class)) {
                value = row.get(identifier, Clob.class);
            } else if (propertyType.equals(Blob.class)) {
                value = row.get(identifier, Blob.class);
            } else {
                value = row.get(identifier, propertyType);
            }

            document.put(identifier, value);
        }
    }

    public static boolean containsColumn(RowMetadata metadata, String name) {
        return containsColumn(getColumnMetadata(metadata), name);
    }

    /**
     * Check whether the column {@code name} is contained in {@link RowMetadata}. The check happens case-insensitive.
     *
     * @param columns the metadata to inspect.
     * @param name    column name.
     * @return {@code true} if the metadata contains the column {@code name}.
     */
    public static boolean containsColumn(Iterable<? extends ReadableMetadata> columns, String name) {

        for (ReadableMetadata columnMetadata : columns) {
            if (name.equalsIgnoreCase(columnMetadata.getName())) {
                return true;
            }
        }

        return false;
    }

    public static Iterable<? extends ColumnMetadata> getColumnMetadata(RowMetadata metadata) {
        return metadata.getColumnMetadatas();
    }

    @Override
    public @NotNull RowDocument toRowDocument(@NotNull Class<?> type, @NotNull Readable row,
                                              @Nullable Iterable<? extends ReadableMetadata> metadata) {

        RowDocument document = new RowDocument();
        RelationalPersistentEntity<?> persistentEntity = getMappingContext().getPersistentEntity(type);

        if (persistentEntity != null) {
            captureRowValues(row, metadata, document, persistentEntity);
        }

        if (metadata != null) {
            for (ReadableMetadata m : metadata) {

                if (document.containsKey(m.getName())) {
                    continue;
                }

                document.put(m.getName(), row.get(m.getName()));
            }
        }

        return document;
    }
}
