package tn.tp.dev.microservice_customer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.tp.dev.microservice_customer.entities.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

}