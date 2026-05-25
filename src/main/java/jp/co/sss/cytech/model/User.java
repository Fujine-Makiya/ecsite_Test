package jp.co.sss.cytech.model;

import lombok.Data;

@Data
public class User {
    private Integer id;
    private String name;
    private String nameKana;
    private String email;
    private String password;
    private String phone;
    private String role;
}