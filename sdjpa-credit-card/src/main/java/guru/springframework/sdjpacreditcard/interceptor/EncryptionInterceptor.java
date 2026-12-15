package guru.springframework.sdjpacreditcard.interceptor;

import org.hibernate.Interceptor;
import org.hibernate.type.Type;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class EncryptionInterceptor implements Interceptor {

	@Override
	public boolean onPersist(Object entity, Object id, Object[] state, String[] propertyNames, Type[] types) {
		log.info("onPersist");
		// TODO Auto-generated method stub
		return Interceptor.super.onPersist(entity, id, state, propertyNames, types);
	}

	@Override
	public boolean onLoad(Object entity, Object id, Object[] state, String[] propertyNames, Type[] types) {
		log.info("onLoad");
		// TODO Auto-generated method stub
		return Interceptor.super.onLoad(entity, id, state, propertyNames, types);
	}

	@Override
	public boolean onFlushDirty(Object entity, Object id, Object[] currentState, Object[] previousState, String[] propertyNames, Type[] types) {
		log.info("onFlushDirty");
		// TODO Auto-generated method stub
		return Interceptor.super.onFlushDirty(entity, id, currentState, previousState, propertyNames, types);
	}
}
