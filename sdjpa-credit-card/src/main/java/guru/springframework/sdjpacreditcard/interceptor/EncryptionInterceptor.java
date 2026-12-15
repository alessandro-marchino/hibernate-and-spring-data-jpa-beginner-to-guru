package guru.springframework.sdjpacreditcard.interceptor;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import org.flywaydb.core.internal.util.StringUtils;
import org.hibernate.Interceptor;
import org.hibernate.type.Type;
import org.springframework.stereotype.Component;

import guru.springframework.sdjpacreditcard.services.EncryptionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class EncryptionInterceptor implements Interceptor {
	private final EncryptionService encryptionService;

	@Override
	public boolean onPersist(Object entity, Object id, Object[] state, String[] propertyNames, Type[] types) {
		log.info("onPersist");
		Object[] newState = processFields(entity, state, propertyNames, ProcessType.ON_PERSIST);
		return Interceptor.super.onPersist(entity, id, newState, propertyNames, types);
	}

	@Override
	public boolean onLoad(Object entity, Object id, Object[] state, String[] propertyNames, Type[] types) {
		log.info("onLoad");
		Object[] newState = processFields(entity, state, propertyNames, ProcessType.ON_LOAD);
		return Interceptor.super.onLoad(entity, id, newState, propertyNames, types);
	}

	@Override
	public boolean onFlushDirty(Object entity, Object id, Object[] currentState, Object[] previousState, String[] propertyNames, Type[] types) {
		log.info("onFlushDirty");
		Object[] newState = processFields(entity, currentState, propertyNames, ProcessType.ON_FLUSH_DIRTY);
		return Interceptor.super.onFlushDirty(entity, id, newState, previousState, propertyNames, types);
	}

	private static enum ProcessType {
		ON_PERSIST, ON_LOAD, ON_FLUSH_DIRTY
	}

	private Object[] processFields(Object entity, Object[] state, String[] propertyNames, ProcessType type) {
		List<String> annotationFields = getAnnotationFields(entity);
		for(String field : annotationFields) {
			for(int i = 0; i < propertyNames.length; i++) {
				if(field.equals(propertyNames[i])) {
					if(state[i] != null && StringUtils.hasText(state[i].toString())) {
						if(type == ProcessType.ON_PERSIST || type == ProcessType.ON_FLUSH_DIRTY) {
							state[i] = encryptionService.encrypt(state[i].toString());
						} else if(type == ProcessType.ON_LOAD) {
							state[i] = encryptionService.decrypt(state[i].toString());
						}
					}
				}
			}
		}
		return state;
	}

	@SuppressWarnings("null")
	private List<String> getAnnotationFields(Object entity) {
		return Arrays.stream(entity.getClass().getDeclaredFields())
			.filter(f -> !Objects.isNull(f.getAnnotation(EncryptedString.class)))
			.map(Field::getName)
			.toList();
	}
}
