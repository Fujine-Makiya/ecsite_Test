package jp.co.sss.cytech.model;

import lombok.Data;

@Data
public class CartItem {
    private Integer id;
    private Integer userId;
    private Integer productId;
    private Integer quantity;
    private String productName;
    private String maker;
    private Integer price;
    private Integer stock;
    private String imagePath;

    public int getTaxIncludedPrice() {
        return (int) Math.floor(price * 1.1);
    }

    public int getSubtotal() {
        return getTaxIncludedPrice() * quantity;
    }
}