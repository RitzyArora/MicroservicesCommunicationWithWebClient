package com.example.order_service.DTO;

public class OrderResponse {
    private Long id;
    private String productName;
    private User user;

    public OrderResponse(Long id, String productName, User user) {
        this.id = id;
        this.productName = productName;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
