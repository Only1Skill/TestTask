package com.example.testtask.routing;

import com.example.testtask.config.AppProperties;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class DatabaseRouterTest {

    private final DatabaseRouter databaseRouter = new DatabaseRouter(new AppProperties());

    @Test
    void shouldResolveDatabaseIndexByModulo() {
        assertThat(databaseRouter.resolveDatabaseIndex(0, 3)).isZero();
        assertThat(databaseRouter.resolveDatabaseIndex(1, 3)).isEqualTo(1);
        assertThat(databaseRouter.resolveDatabaseIndex(2, 3)).isEqualTo(2);
        assertThat(databaseRouter.resolveDatabaseIndex(3, 3)).isZero();
        assertThat(databaseRouter.resolveDatabaseIndex(4, 3)).isEqualTo(1);
    }

    @Test
    void shouldSupportNegativeType() {
        assertThat(databaseRouter.resolveDatabaseIndex(-1, 3)).isEqualTo(2);
        assertThat(databaseRouter.resolveDatabaseIndex(-2, 3)).isEqualTo(1);
        assertThat(databaseRouter.resolveDatabaseIndex(-3, 3)).isZero();
    }
}
