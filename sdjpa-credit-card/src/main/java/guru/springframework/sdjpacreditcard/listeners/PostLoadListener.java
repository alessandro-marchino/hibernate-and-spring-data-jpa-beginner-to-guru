package guru.springframework.sdjpacreditcard.listeners;

import org.hibernate.event.spi.PostLoadEvent;
import org.hibernate.event.spi.PostLoadEventListener;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class PostLoadListener implements PostLoadEventListener {

	@Override
	public void onPostLoad(PostLoadEvent event) {
		log.info("In PostLoad");
	}
}
