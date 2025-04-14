package io.gitee.n__n.sqlite.spring.data.r2dbc.support;

import io.r2dbc.spi.ConnectionFactory;
import org.springframework.r2dbc.core.binding.BindMarkersFactory;
import org.springframework.r2dbc.core.binding.BindMarkersFactoryResolver;

/**
 * <br>
 * Create by IDEA.
 *
 * @author 李会祥
 * @since 2025/4/11
 */
public final class SqliteBindMarkersFactoryProvider implements BindMarkersFactoryResolver.BindMarkerFactoryProvider {
    @Override
    public BindMarkersFactory getBindMarkers(ConnectionFactory connectionFactory) {
        if (connectionFactory.getMetadata().getName().equals("sqlite")) {
            return BindMarkersFactory.indexed("$", 1);
        }
        return null;
    }
}
