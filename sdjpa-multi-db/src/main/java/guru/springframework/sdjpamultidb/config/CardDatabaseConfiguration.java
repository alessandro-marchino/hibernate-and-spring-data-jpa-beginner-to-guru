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

import guru.springframework.sdjpamultidb.domain.creditcard.CreditCard;

@Configuration
@EnableJpaRepositories(basePackages = "guru.springframework.sdjpamultidb.repositories.creditcard",
	entityManagerFactoryRef = "cardEntityManagerFactory",
	transactionManagerRef = "cardTransactionManager")
public class CardDatabaseConfiguration {

	@Bean
	@ConfigurationProperties("spring.card.datasource")
	DataSourceProperties cardDataSourceProperties() {
		return new DataSourceProperties();
	}

	@Bean
	@ConfigurationProperties("spring.card.datasource.hikari")
	DataSource cardDataSource(@Qualifier("cardDataSourceProperties") DataSourceProperties cardDataSourceProperties) {
		return cardDataSourceProperties.initializeDataSourceBuilder()
			.type(HikariDataSource.class)
			.build();
	}

	@Bean
	LocalContainerEntityManagerFactoryBean cardEntityManagerFactory(@Qualifier("cardDataSource") DataSource cardDataSource, EntityManagerFactoryBuilder builder) {
		return builder
			.dataSource(cardDataSource)
			.packages(CreditCard.class)
			.persistenceUnit("card")
			.properties(Map.ofEntries(
				Map.entry("hibernate.hbm2ddl.auto", "validate"),
				Map.entry("hibernate.physical_naming_strategy", PhysicalNamingStrategySnakeCaseImpl.class.getName())
			))
			.build();
	}

	@Bean
	PlatformTransactionManager cardTransactionManager(@Qualifier("cardEntityManagerFactory") LocalContainerEntityManagerFactoryBean cardEntityManagerFactory) {
		return new JpaTransactionManager(cardEntityManagerFactory.getObject());
	}
}
