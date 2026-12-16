package guru.springframework.sdjpacreditcard.config;

import org.springframework.boot.hibernate.autoconfigure.HibernatePropertiesCustomizer;
// import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import guru.springframework.sdjpacreditcard.interceptor.EncryptionInterceptor;

@Configuration
public class InterceptorRegistration {

	// @Bean
	HibernatePropertiesCustomizer hibernatePropertiesCustomizer(EncryptionInterceptor encryptionInterceptor) {
		return hibernateProperties -> {
			hibernateProperties.put("hibernate.session_factory.interceptor", encryptionInterceptor);
		};
	}

}
