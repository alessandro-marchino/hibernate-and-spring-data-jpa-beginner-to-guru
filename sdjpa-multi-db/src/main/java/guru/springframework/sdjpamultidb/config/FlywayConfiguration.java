package guru.springframework.sdjpamultidb.config;

import org.flywaydb.core.Flyway;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FlywayConfiguration {

	@Bean
	@ConfigurationProperties("spring.card.flyway")
	DataSourceProperties cardFlywayDatasourceProps() {
		return new DataSourceProperties();
	}
	@Bean
	@ConfigurationProperties("spring.cardholder.flyway")
	DataSourceProperties cardHolderFlywayDatasourceProps() {
		return new DataSourceProperties();
	}
	@Bean
	@ConfigurationProperties("spring.pan.flyway")
	DataSourceProperties panFlywayDatasourceProps() {
		return new DataSourceProperties();
	}

	@Bean(initMethod = "migrate")
	Flyway flywayCard(@Qualifier("cardFlywayDatasourceProps") DataSourceProperties cardFlywayDatasourceProps) {
		return Flyway.configure()
			.dataSource(cardFlywayDatasourceProps.getUrl(), cardFlywayDatasourceProps.getUsername(), cardFlywayDatasourceProps.getPassword())
			.locations("classpath:/db/migrations/card")
			.load();
	}
	@Bean(initMethod = "migrate")
	Flyway flywayCardHolder(@Qualifier("cardHolderFlywayDatasourceProps") DataSourceProperties cardHolderFlywayDatasourceProps) {
		return Flyway.configure()
			.dataSource(cardHolderFlywayDatasourceProps.getUrl(), cardHolderFlywayDatasourceProps.getUsername(), cardHolderFlywayDatasourceProps.getPassword())
			.locations("classpath:/db/migrations/cardholder")
			.load();
	}
	@Bean(initMethod = "migrate")
	Flyway flywayPan(@Qualifier("panFlywayDatasourceProps") DataSourceProperties panFlywayDatasourceProps) {
		return Flyway.configure()
			.dataSource(panFlywayDatasourceProps.getUrl(), panFlywayDatasourceProps.getUsername(), panFlywayDatasourceProps.getPassword())
			.locations("classpath:/db/migrations/pan")
			.load();
	}
}
