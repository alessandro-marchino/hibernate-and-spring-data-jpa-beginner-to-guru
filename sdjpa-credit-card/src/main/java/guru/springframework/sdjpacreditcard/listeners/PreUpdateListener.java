package guru.springframework.sdjpacreditcard.listeners;

import org.hibernate.event.spi.PreUpdateEvent;
import org.hibernate.event.spi.PreUpdateEventListener;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class PreUpdateListener implements PreUpdateEventListener {

	@Override
	public boolean onPreUpdate(PreUpdateEvent event) {
		log.info("In PreUpdate");
		return false;
	}
}
