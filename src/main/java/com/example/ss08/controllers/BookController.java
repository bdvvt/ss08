package com.example.ss08.controllers;


import com.example.ss08.models.dto.req.BookCreateDTO;
import com.example.ss08.models.dto.req.BookUpdateStockDTO;
import com.example.ss08.models.dto.wrapper.ApiResponse;
import com.example.ss08.models.services.IBookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {
    private final IBookService bookService;
    @PostMapping
    public ResponseEntity<?> addNewBook(@Valid @ModelAttribute BookCreateDTO req) {
        return ResponseEntity.status(201).body(
                ApiResponse.builder()
                        .status("SUCCESS")
                        .message("Add New Student Successfully")
                        .data(bookService.createBook(req))
                        .build()
        );
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateBook(@PathVariable Long id, @Valid @ModelAttribute  BookUpdateStockDTO req){
        return ResponseEntity.status(200).body(
                ApiResponse.builder()
                        .status("SUCCESS")
                        .message("Updated Book Successfully")
                        .data(bookService.updateBook(id,req))
                        .build()
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.builder()
                        .status("SUCCESS")
                        .message("Get Student Successfully")
                        .data(bookService.findById(id))
                        .build()
        );
    }
}
