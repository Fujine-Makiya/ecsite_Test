package jp.co.sss.cytech.model;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class Review {
    private Integer id;
    private Integer userId;
    private Integer productId;
    private Integer rating;
    private String comment;
    private LocalDateTime createdAt;
    private String userName;
}