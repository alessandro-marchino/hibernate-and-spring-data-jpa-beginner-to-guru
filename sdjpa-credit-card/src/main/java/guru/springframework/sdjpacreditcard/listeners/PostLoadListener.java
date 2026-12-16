package guru.springframework.sdjpacreditcard.listeners;

import org.hibernate.event.spi.PostLoadEvent;
import org.hibernate.event.spi.PostLoadEventListener;
import org.springframework.stereotype.Component;

import guru.springframework.sdjpacreditcard.services.EncryptionService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class PostLoadListener extends AbstractEncryptionListener implements PostLoadEventListener {

	public PostLoadListener(EncryptionService encryptionService) {
		super(encryptionService);
	}

	@Override
	public void onPostLoad(PostLoadEvent event) {
		log.info("In PostLoad");
		this.decrypt(event.getEntity());
	}
}
