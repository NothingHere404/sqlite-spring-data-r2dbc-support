package io.gitee.n__n.sqlite.spring.data.r2dbc.support;

import org.springframework.boot.autoconfigure.AutoConfiguration;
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
@EnableTransactionManagement(proxyTargetClass = true)
public class SqliteR2dbcAutoConfiguration {
    @Bean
    public MappingR2dbcConverter r2dbcConverter(R2dbcMappingContext mappingContext, R2dbcCustomConversions r2dbcCustomConversions) {
        return new SqliteMappingR2dbcConverter(mappingContext, r2dbcCustomConversions);
    }
}
