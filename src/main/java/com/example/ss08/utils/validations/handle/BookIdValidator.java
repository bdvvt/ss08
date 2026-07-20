package com.example.ss08.utils.validations.handle;

import com.example.ss08.models.repositories.IBookRepository;
import com.example.ss08.utils.validations.annotations.ExistingBookId;
import com.example.ss08.utils.validations.annotations.FileExtension;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@RequiredArgsConstructor
public class BookIdValidator implements ConstraintValidator<ExistingBookId, Long> {
    private final IBookRepository bookRepository;

    @Override
    public boolean isValid(Long bookId, ConstraintValidatorContext constraintValidatorContext) {
        if (bookId == null) {
            return false;
        }
        return bookRepository.existsById(bookId);
    }

    @Override
    public void initialize(ExistingBookId constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }
}
