package com.example.ss08.models.services;

import com.example.ss08.models.dto.req.BorrowCreateDTO;
import com.example.ss08.models.entities.Borrow;

public interface IBorrowService {
    Borrow createBorrow(BorrowCreateDTO req);
}
