package io.gitee.n__n.sqlite.spring.data.r2dbc.support;

import io.gitee.n__n.r2dbc.sqlite.SqliteStatement;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.data.r2dbc.convert.MappingR2dbcConverter;
import org.springframework.data.r2dbc.convert.R2dbcCustomConversions;
import org.springframework.data.r2dbc.mapping.R2dbcMappingContext;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * <br>
 * Create by IDEA.
 *
 * @author 李会祥
 * @since 2025/4/17
 */
@AutoConfiguration
@ConditionalOnClass({SqliteStatement.class})
@EnableTransactionManagement(proxyTargetClass = true)
public class SqliteR2dbcAutoConfiguration {
    @Bean
    @ConditionalOnMissingBean(MappingR2dbcConverter.class)
    @ConditionalOnBean({R2dbcMappingContext.class, R2dbcCustomConversions.class})
    public MappingR2dbcConverter r2dbcConverter(R2dbcMappingContext mappingContext, R2dbcCustomConversions r2dbcCustomConversions) {
        return new SqliteMappingR2dbcConverter(mappingContext, r2dbcCustomConversions);
    }
}
