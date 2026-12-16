package guru.springframework.sdjpacreditcard.listeners;

import org.hibernate.event.spi.PreInsertEvent;
import org.hibernate.event.spi.PreInsertEventListener;
import org.springframework.stereotype.Component;

import guru.springframework.sdjpacreditcard.services.EncryptionService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class PreInsertListener extends AbstractEncryptionListener implements PreInsertEventListener {

	public PreInsertListener(EncryptionService encryptionService) {
		super(encryptionService);
	}

	@Override
	public boolean onPreInsert(PreInsertEvent event) {
		log.info("In PreInsert");
		this.encrypt(event.getState(), event.getPersister().getPropertyNames(), event.getEntity());
		return false;
	}
}
