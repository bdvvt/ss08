package com.example.ss08.models.dto.req;

import com.example.ss08.utils.validations.annotations.FileExtension;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookCreateDTO {
    private String title;
    private String author;
    private Integer stock;
    @FileExtension(allowedExtensions = {".jpg",".png",".webp"},message = "File không đúng định dạng")
    private MultipartFile coverImage;
}
