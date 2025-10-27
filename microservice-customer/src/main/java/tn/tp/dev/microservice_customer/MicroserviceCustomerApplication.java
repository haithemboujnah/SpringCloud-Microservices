package tn.tp.dev.microservice_customer;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import tn.tp.dev.microservice_customer.entities.Customer;
import tn.tp.dev.microservice_customer.repositories.CustomerRepository;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

import java.util.List;

@SpringBootApplication
@EnableDiscoveryClient
public class MicroserviceCustomerApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroserviceCustomerApplication.class, args);
	}

    @Bean
    CommandLineRunner initDatabase(CustomerRepository repo) {
        return args -> {
            repo.saveAll(List.of(
                    new Customer(null, "Alice","alice@mail.com"),
                    new Customer(null, "Bob", "bob@mail.com")
            ));
        };
    }

}
