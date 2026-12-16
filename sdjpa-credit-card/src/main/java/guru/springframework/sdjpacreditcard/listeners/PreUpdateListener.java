package guru.springframework.sdjpacreditcard.listeners;

import org.hibernate.event.spi.PreUpdateEvent;
import org.hibernate.event.spi.PreUpdateEventListener;
import org.springframework.stereotype.Component;

import guru.springframework.sdjpacreditcard.services.EncryptionService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class PreUpdateListener extends AbstractEncryptionListener implements PreUpdateEventListener {

	public PreUpdateListener(EncryptionService encryptionService) {
		super(encryptionService);
	}

	@Override
	public boolean onPreUpdate(PreUpdateEvent event) {
		log.info("In PreUpdate");
		this.encrypt(event.getState(), event.getPersister().getPropertyNames(), event.getEntity());
		return false;
	}
}
