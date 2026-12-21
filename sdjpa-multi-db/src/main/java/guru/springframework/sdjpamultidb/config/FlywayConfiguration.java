package guru.springframework.sdjpamultidb.config;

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
}
