package jp.co.sss.cytech.form;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class MypageForm {

    @NotBlank(message = "名前を入力してください")
    private String name;

    private String nameKana;

    private String phone;
}