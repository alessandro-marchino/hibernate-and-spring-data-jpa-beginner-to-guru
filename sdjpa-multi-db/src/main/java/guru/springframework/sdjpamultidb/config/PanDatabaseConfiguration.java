package guru.springframework.sdjpamultidb.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class PanDatabaseConfiguration {

	@Bean
	@Primary
	@ConfigurationProperties("spring.pan.datasource")
	DataSourceProperties panDataSourceProperties() {
		return new DataSourceProperties();
	}
}
