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
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

import com.zaxxer.hikari.HikariDataSource;

import guru.springframework.sdjpamultidb.domain.cardholder.CreditCardHolder;

@Configuration
@EnableJpaRepositories(basePackages = "guru.springframework.sdjpamultidb.repositories.cardholder",
	entityManagerFactoryRef = "cardHolderEntityManagerFactory",
	transactionManagerRef = "cardHolderTransactionManager")
public class CardHolderDatabaseConfiguration {

	@Bean
	@ConfigurationProperties("spring.cardholder.datasource")
	DataSourceProperties cardHolderDataSourceProperties() {
		return new DataSourceProperties();
	}

	@Bean
	@ConfigurationProperties("spring.cardholder.datasource.hikari")
	DataSource cardHolderDataSource(@Qualifier("cardHolderDataSourceProperties") DataSourceProperties cardHolderDataSourceProperties) {
		return cardHolderDataSourceProperties.initializeDataSourceBuilder()
			.type(HikariDataSource.class)
			.build();
	}

	@Bean
	LocalContainerEntityManagerFactoryBean cardHolderEntityManagerFactory(@Qualifier("cardHolderDataSource") DataSource cardHolderDataSource, EntityManagerFactoryBuilder builder) {
		return builder
			.dataSource(cardHolderDataSource)
			.packages(CreditCardHolder.class)
			.persistenceUnit("cardholder")
			.properties(Map.ofEntries(
				Map.entry("hibernate.hbm2ddl.auto", "validate"),
				Map.entry("hibernate.physical_naming_strategy", PhysicalNamingStrategySnakeCaseImpl.class.getName())
			))
			.build();
	}

	@Bean
	PlatformTransactionManager cardHolderTransactionManager(@Qualifier("cardHolderEntityManagerFactory") LocalContainerEntityManagerFactoryBean cardHolderEntityManagerFactory) {
		return new JpaTransactionManager(cardHolderEntityManagerFactory.getObject());
	}
}
