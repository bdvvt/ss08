package com.example.ss08.models.services;

import com.example.ss08.models.dto.req.BookCreateDTO;
import com.example.ss08.models.dto.req.BookUpdateStockDTO;
import com.example.ss08.models.entities.Book;

public interface IBookService {
    Book createBook(BookCreateDTO req);
    Book updateBook(Long id, BookUpdateStockDTO req);
    Book findById(Long id);
}
