package jp.co.sss.cytech.model;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class Order {
    private Integer id;
    private Integer userId;
    private String name;
    private String address;
    private String apartment;
    private String cardNumber;
    private String cardExpiry;
    private Integer totalPrice;
    private LocalDateTime createdAt;
    private List<OrderItem> orderItems;
}