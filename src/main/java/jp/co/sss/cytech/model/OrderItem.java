package jp.co.sss.cytech.model;

import lombok.Data;

@Data
public class OrderItem {
    private Integer id;
    private Integer orderId;
    private Integer productId;
    private Integer quantity;
    private Integer price;
    private String productName;
}