package tn.tp.dev.microservice_order.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "order-db")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String produit;
    private int quantité;
    private Long customerId;

    public Order() {

    }

    public Order(Long id, String produit, int quantité, Long customerId) {
        this.id = id;
        this.produit = produit;
        this.quantité = quantité;
        this.customerId = customerId;
    }

    public Long getId() {
        return id;
    }

    public String getProduit() {
        return produit;
    }

    public int getQuantité() {
        return quantité;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setProduit(String produit) {
        this.produit = produit;
    }

    public void setQuantité(int quantité) {
        this.quantité = quantité;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
}

