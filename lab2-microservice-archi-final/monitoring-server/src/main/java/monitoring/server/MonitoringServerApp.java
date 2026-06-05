package monitoring.server;

import de.codecentric.boot.admin.server.config.EnableAdminServer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableAdminServer
public class MonitoringServerApp {

    public static void main(String[] args) {
        SpringApplication.run(MonitoringServerApp.class, args);
    }
}