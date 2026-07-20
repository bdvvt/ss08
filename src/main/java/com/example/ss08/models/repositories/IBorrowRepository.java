package com.example.ss08.models.repositories;

import com.example.ss08.models.entities.Borrow;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IBorrowRepository extends JpaRepository<Borrow, Long> {
}
