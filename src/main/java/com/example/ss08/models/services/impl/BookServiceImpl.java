package com.example.ss08.models.services.impl;

import com.example.ss08.exceptions.NotFoundException;
import com.example.ss08.models.dto.req.BookCreateDTO;
import com.example.ss08.models.dto.req.BookUpdateStockDTO;
import com.example.ss08.models.entities.Book;
import com.example.ss08.models.repositories.IBookRepository;
import com.example.ss08.models.services.IBookService;
import com.example.ss08.models.services.uploads.UploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements IBookService {
    private final IBookRepository bookRepository;
    private final UploadService uploadService;

    @Override
    public Book createBook(BookCreateDTO req) {
        Book book = Book.builder()
                .title(req.getTitle())
                .author(req.getAuthor())
                .stock(req.getStock())
                .coverUrl(uploadService.upload(req.getCoverImage()))
                .build();
        return bookRepository.save(book);
    }

    @Override
    public Book updateBook(Long id, BookUpdateStockDTO req) {
        Book updateBook = bookRepository.findById(id).orElseThrow(() -> new NotFoundException("Book not found"));
        updateBook.setStock(req.getStock());
        return bookRepository.save(updateBook);
    }

    @Override
    public Book findById(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new NotFoundException("Book not found"));
    }
}
