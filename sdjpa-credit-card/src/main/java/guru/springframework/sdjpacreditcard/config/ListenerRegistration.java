package guru.springframework.sdjpacreditcard.config;

import org.hibernate.event.service.spi.EventListenerRegistry;
import org.hibernate.event.spi.EventType;
import org.hibernate.internal.SessionFactoryImpl;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.stereotype.Component;

import guru.springframework.sdjpacreditcard.listeners.PostLoadListener;
import guru.springframework.sdjpacreditcard.listeners.PreInsertListener;
import guru.springframework.sdjpacreditcard.listeners.PreUpdateListener;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ListenerRegistration implements BeanPostProcessor {
	private final PostLoadListener postLoadListener;
	private final PreInsertListener preInsertListener;
	private final PreUpdateListener preUpdateListener;

	@Override
	public @Nullable Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
		if(bean instanceof LocalContainerEntityManagerFactoryBean lemf) {
			SessionFactoryImpl sessionFactoryImpl = (SessionFactoryImpl) lemf.getNativeEntityManagerFactory();
			EventListenerRegistry registry = sessionFactoryImpl.getServiceRegistry().getService(EventListenerRegistry.class);
			registry.appendListeners(EventType.POST_LOAD, postLoadListener);
			registry.appendListeners(EventType.PRE_INSERT, preInsertListener);
			registry.appendListeners(EventType.PRE_UPDATE, preUpdateListener);
		}

		return bean;
	}

}
