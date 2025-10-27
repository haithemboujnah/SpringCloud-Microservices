package tn.tp.dev.microservice_order.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import tn.tp.dev.microservice_order.entities.Customer;
import tn.tp.dev.microservice_order.entities.Order;
import tn.tp.dev.microservice_order.repositories.OrderRepository;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private RestTemplate restTemplate;
    @GetMapping

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @GetMapping("/with-customer/{id}")
    public Map<String, Object> getOrderWithCustomer(@PathVariable Long id) {
        Order order = orderRepository.findById(id).orElseThrow();
        Customer customer = restTemplate.getForObject("http://localhost:8081/customers/" +
                        order.getCustomerId(),Customer.class );
        return Map.of("order", order, "customer", customer);
    }
}

