package com.example.ss08.models.services.impl;

import com.example.ss08.models.dto.req.BookCreateDTO;
import com.example.ss08.models.dto.req.BorrowCreateDTO;
import com.example.ss08.models.entities.Book;
import com.example.ss08.models.entities.Borrow;
import com.example.ss08.models.repositories.IBorrowRepository;
import com.example.ss08.models.services.IBorrowService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BorrowServiceImpl implements IBorrowService {
    private  final IBorrowRepository borrowRepository;

    @Override
    public Borrow createBorrow(BorrowCreateDTO req) {
        Borrow borrow = Borrow.builder()
                .username(req.getUsername())
                .bookId(req.getBookId())
                .build();
        return borrowRepository.save(borrow);
    }
}
