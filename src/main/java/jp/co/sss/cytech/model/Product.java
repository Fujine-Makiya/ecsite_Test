package jp.co.sss.cytech.model;

import lombok.Data;

@Data
public class Product {
    private Integer id;
    private Integer categoryId;
    private String categoryName;
    private String name;
    private String maker;
    private Integer price;
    private Integer stock;
    private String imagePath;
    private Integer isSale;
    private Integer saleMonth;

    public int getTaxIncludedPrice() {
        return (int) Math.floor(price * 1.1);
    }
}