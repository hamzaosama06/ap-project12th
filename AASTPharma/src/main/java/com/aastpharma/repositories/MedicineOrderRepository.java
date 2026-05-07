package com.aastpharma.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aastpharma.models.MedicineOrder;

public interface MedicineOrderRepository extends JpaRepository<MedicineOrder, Long> {
}
