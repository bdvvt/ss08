package com.example.ss08.models.dto.req;

import com.example.ss08.utils.validations.annotations.ExistingBookId;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BorrowCreateDTO {
    @NotBlank(message = "Tên người dùng không được để trống")
    private String username;

    @NotNull(message = "Mã sách không được để trống")
    @ExistingBookId
    private Long bookId;
}
