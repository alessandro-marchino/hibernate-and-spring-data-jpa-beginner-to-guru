package guru.springframework.sdjpacreditcard.listeners;

import java.lang.reflect.Field;

import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.util.ReflectionUtils;

import guru.springframework.sdjpacreditcard.interceptor.EncryptedString;
import guru.springframework.sdjpacreditcard.services.EncryptionService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class AbstractEncryptionListener {

	private final EncryptionService encryptionService;

	public void encrypt(Object[] state, String[] propertyNames, Object entity) {
		ReflectionUtils.doWithFields(entity.getClass(), field -> encryptField(field, state, propertyNames), this::isFieldEncrypted);
	}

	private void encryptField(Field field, Object[] state, String[] propertyNames) {
		int idx = getPropertyIndex(field.getName(), propertyNames);
		Object currentValue = state[idx];
		if(currentValue != null) {
			state[idx] = encryptionService.encrypt(currentValue.toString());
		}
	}

	public void decrypt(Object entity) {
		ReflectionUtils.doWithFields(entity.getClass(), field -> decryptField(field, entity), this::isFieldEncrypted);
	}

	private void decryptField(Field field, Object entity) {
		field.setAccessible(true);
		Object value = ReflectionUtils.getField(field, entity);
		if(value != null) {
			ReflectionUtils.setField(field, entity, encryptionService.decrypt(value.toString()));
		}
	}

	private boolean isFieldEncrypted(Field field) {
		return AnnotationUtils.findAnnotation(field, EncryptedString.class) != null;
	}

	private int getPropertyIndex(String name, String[] properties) {
		for(int i = 0; i < properties.length; i++) {
			if(name.equals(properties[i])) {
				return i;
			}
		}
		throw new IllegalArgumentException("Property not found: " + name);
	}
}
