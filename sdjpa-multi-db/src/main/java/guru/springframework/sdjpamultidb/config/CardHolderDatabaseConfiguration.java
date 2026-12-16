package guru.springframework.sdjpamultidb.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CardHolderDatabaseConfiguration {

	@Bean
	@ConfigurationProperties("spring.cardholder.datasource")
	DataSourceProperties cardHolderDataSourceProperties() {
		return new DataSourceProperties();
	}
}
