package com.example.ss08.controllers;

import com.example.ss08.models.dto.req.BookCreateDTO;
import com.example.ss08.models.dto.req.BorrowCreateDTO;
import com.example.ss08.models.dto.wrapper.ApiResponse;
import com.example.ss08.models.services.IBookService;
import com.example.ss08.models.services.IBorrowService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/borrows")
@RequiredArgsConstructor
public class BorrowController {
    private final IBorrowService borrowService;

    @PostMapping
    public ResponseEntity<?> addNewBorrow(@Valid @ModelAttribute BorrowCreateDTO req) {
        return ResponseEntity.status(201).body(
                ApiResponse.builder()
                        .status("SUCCESS")
                        .message("Add New Student Successfully")
                        .data(borrowService.createBorrow(req))
                        .build()
        );
    }
}
