package guru.springframework.sdjpamultidb.config;

import java.util.Map;

import javax.sql.DataSource;

import org.hibernate.boot.model.naming.PhysicalNamingStrategySnakeCaseImpl;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.boot.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

import com.zaxxer.hikari.HikariDataSource;

import guru.springframework.sdjpamultidb.domain.pan.CreditCardPAN;

@Configuration
@EnableJpaRepositories(basePackages = "guru.springframework.sdjpamultidb.repositories.pan",
	entityManagerFactoryRef = "panEntityManagerFactory",
	transactionManagerRef = "panTransactionManager")
public class PanDatabaseConfiguration {

	@Bean
	@Primary
	@ConfigurationProperties("spring.pan.datasource")
	DataSourceProperties panDataSourceProperties() {
		return new DataSourceProperties();
	}

	@Bean
	@Primary
	@ConfigurationProperties("spring.pan.datasource.hikari")
	DataSource panDataSource(@Qualifier("panDataSourceProperties") DataSourceProperties panDataSourceProperties) {
		return panDataSourceProperties.initializeDataSourceBuilder()
			.type(HikariDataSource.class)
			.build();
	}

	@Bean
	@Primary
	LocalContainerEntityManagerFactoryBean panEntityManagerFactory(@Qualifier("panDataSource") DataSource panDataSource, EntityManagerFactoryBuilder builder) {
		return builder
			.dataSource(panDataSource)
			.packages(CreditCardPAN.class)
			.persistenceUnit("pan")
			.properties(Map.ofEntries(
				Map.entry("hibernate.hbm2ddl.auto", "validate"),
				Map.entry("hibernate.physical_naming_strategy", PhysicalNamingStrategySnakeCaseImpl.class.getName())
			))
			.build();
	}

	@Bean
	@Primary
	PlatformTransactionManager panTransactionManager(@Qualifier("panEntityManagerFactory") LocalContainerEntityManagerFactoryBean panEntityManagerFactory) {
		return new JpaTransactionManager(panEntityManagerFactory.getObject());
	}
}
