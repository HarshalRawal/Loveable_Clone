package Lovable_Clone;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.server.context.WebServerInitializedEvent;
import org.springframework.context.event.EventListener;

@Slf4j
@SpringBootApplication
public class LovableCloneApplication {

	public static void main(String[] args) {
		SpringApplication.run(LovableCloneApplication.class, args);

	}
	@EventListener
	public void onServerReady(WebServerInitializedEvent event){
	       int port  = event.getWebServer().getPort();
		   log.info("Server is running on port {}",port);
		   log.info("URI = http://localhost:{}",port);
	}
}
