package jp.co.sss.cytech.form;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class OrderForm {

    @NotBlank(message = "名前を入力してください")
    private String name;

    @NotBlank(message = "住所を入力してください")
    private String address;

    private String apartment;

    @NotBlank(message = "カード番号を入力してください")
    @Pattern(regexp = "\\d{16}", message = "カード番号は16桁の数字で入力してください")
    private String cardNumber;

    @NotBlank(message = "有効期限を入力してください")
    @Pattern(regexp = "\\d{2}/\\d{2}", message = "有効期限は MM/YY 形式で入力してください")
    private String cardExpiry;
}