package com.example.taskapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record TaskRequest(
        @NotBlank(message = "内容を入力してください。")
        @Size(max = 50, message = "内容は50文字以内で入力してください。")
        String content,

        @NotBlank(message = "ステータスを入力してください。")
        // 空白のみの場合は@NotBlankだけがエラーになるよう、@NotBlankと同じ基準の空白をここでは許可する
        @Pattern(regexp = "\\p{javaWhitespace}*|TODO|IN_PROGRESS|DONE",
                message = "ステータスはTODO、IN_PROGRESS、DONEのいずれかを入力してください。")
        String status
) {

}
