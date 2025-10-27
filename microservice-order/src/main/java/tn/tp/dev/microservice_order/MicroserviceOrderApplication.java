package tn.tp.dev.microservice_order;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;
import tn.tp.dev.microservice_order.entities.Order;
import tn.tp.dev.microservice_order.repositories.OrderRepository;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

import java.util.List;

@SpringBootApplication
@EnableDiscoveryClient
public class MicroserviceOrderApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroserviceOrderApplication.class, args);
	}

        @Bean
        public RestTemplate restTemplate() {
            return new RestTemplate();
        }

        @Bean
        CommandLineRunner initDatabase(OrderRepository repo) {
        return args -> {
            repo.saveAll(List.of(
                    new Order(null, "Laptop", 1, 1L),
                    new Order(null, "Smartphone", 2, 2L),
                    new Order(null, "Headphones", 1, 3L)
            ));
        };
    }
}
