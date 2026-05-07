package com.aastpharma.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aastpharma.models.Medicine;

public interface MedicineRepository extends JpaRepository<Medicine, Long> {
}
