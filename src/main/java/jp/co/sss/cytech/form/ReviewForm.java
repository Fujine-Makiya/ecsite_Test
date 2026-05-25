package jp.co.sss.cytech.form;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ReviewForm {

    @NotBlank(message = "ユーザー名を入力してください")
    private String userName;

    @NotNull(message = "評価を選択してください")
    @Min(value = 1, message = "評価は1以上で入力してください")
    @Max(value = 5, message = "評価は5以下で入力してください")
    private Integer rating;

    @NotBlank(message = "コメントを入力してください")
    @Size(max = 300, message = "コメントは300文字以内で入力してください")
    private String comment;

    private Integer productId;
}