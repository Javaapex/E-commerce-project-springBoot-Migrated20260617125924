package com.jtspringproject.JtSpringProject;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class HibernateConfigurationTest {

    @Mock
    private Properties hibernateProperties;

    @Mock
    private DriverManagerDataSource dataSource;

    @InjectMocks
    private HibernateConfiguration hibernateConfiguration;

    @Value("${db.driver}")
    private String DRIVER;

    @Value("${db.password}")
    private String PASSWORD;

    @Value("${db.url}")
    private String URL;

    @Value("${db.username}")
    private String USERNAME;

    @Value("${hibernate.dialect}")
    private String DIALECT;

    @Value("${hibernate.show_sql}")
    private String SHOW_SQL;

    @Value("${hibernate.hbm2ddl.auto}")
    private String HBM2DDL_AUTO;

    @Value("${entitymanager.packagesToScan}")
    private String PACKAGES_TO_SCAN;

    @BeforeEach
    public void setup() {
        when(hibernateProperties.put("hibernate.dialect", DIALECT)).thenReturn(hibernateProperties);
        when(hibernateProperties.put("hibernate.show_sql", SHOW_SQL)).thenReturn(hibernateProperties);
        when(hibernateProperties.put("hibernate.hbm2ddl.auto", HBM2DDL_AUTO)).thenReturn(hibernateProperties);
        when(dataSource.setDriverClassName(DRIVER)).thenReturn(dataSource);
        when(dataSource.setUrl(URL)).thenReturn(dataSource);
        when(dataSource.setUsername(USERNAME)).thenReturn(dataSource);
        when(dataSource.setPassword(PASSWORD)).thenReturn(dataSource);
    }

    @Test
    public void testDataSource() {
        // Test with valid inputs
        assertThat(hibernateConfiguration.dataSource()).isNotNull();
        assertThat(hibernateConfiguration.dataSource().getDriverClassName()).isEqualTo(DRIVER);
        assertThat(hibernateConfiguration.dataSource().getUrl()).isEqualTo(URL);
        assertThat(hibernateConfiguration.dataSource().getUsername()).isEqualTo(USERNAME);
        assertThat(hibernateConfiguration.dataSource().getPassword()).isEqualTo(PASSWORD);

        // Test with null inputs
        assertThrows(NullPointerException.class, () -> hibernateConfiguration.dataSource().setDriverClassName(null));
        assertThrows(NullPointerException.class, () -> hibernateConfiguration.dataSource().setUrl(null));
        assertThrows(NullPointerException.class, () -> hibernateConfiguration.dataSource().setUsername(null));
        assertThrows(NullPointerException.class, () -> hibernateConfiguration.dataSource().setPassword(null));
    }

    @Test
    public void testSessionFactory() {
        // Test with valid inputs
        assertThat(hibernateConfiguration.sessionFactory()).isNotNull();
        assertThat(hibernateConfiguration.sessionFactory().getPackagesToScan()).isEqualTo(PACKAGES_TO_SCAN);
        assertThat(hibernateConfiguration.sessionFactory().getHibernateProperties().getProperty("hibernate.dialect")).isEqualTo(DIALECT);
        assertThat(hibernateConfiguration.sessionFactory().getHibernateProperties().getProperty("hibernate.show_sql")).isEqualTo(SHOW_SQL);
        assertThat(hibernateConfiguration.sessionFactory().getHibernateProperties().getProperty("hibernate.hbm2ddl.auto")).isEqualTo(HBM2DDL_AUTO);

        // Test with null inputs
        assertThrows(NullPointerException.class, () -> hibernateConfiguration.sessionFactory().setPackagesToScan(null));
        assertThrows(NullPointerException.class, () -> hibernateConfiguration.sessionFactory().getHibernateProperties().put("hibernate.dialect", null));
        assertThrows(NullPointerException.class, () -> hibernateConfiguration.sessionFactory().getHibernateProperties().put("hibernate.show_sql", null));
        assertThrows(NullPointerException.class, () -> hibernateConfiguration.sessionFactory().getHibernateProperties().put("hibernate.hbm2ddl.auto", null));
    }

    @Test
    public void testTransactionManager() {
        // Test with valid inputs
        assertThat(hibernateConfiguration.transactionManager()).isNotNull();
        assertThat(hibernateConfiguration.transactionManager().getSessionFactory()).isEqualTo(hibernateConfiguration.sessionFactory().getObject());

        // Test with null inputs
        assertThrows(NullPointerException.class, () -> hibernateConfiguration.transactionManager().setSessionFactory(null));
    }
}