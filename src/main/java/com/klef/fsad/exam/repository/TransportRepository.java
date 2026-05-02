package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.model.Transport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransportRepository extends JpaRepository<Transport, Integer> {
    // JpaRepository provides built-in save() and deleteById() methods
    // No additional query methods are needed for this exam
}
