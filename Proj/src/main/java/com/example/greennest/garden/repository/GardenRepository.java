package com.example.greennest.garden.repository;

import com.example.greennest.garden.entity.Garden;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GardenRepository extends JpaRepository<Garden, Long> {
    List<Garden> findAllByOwner_IdOrderByNameAsc(Long ownerId);
    Optional<Garden> findByIdAndOwner_Id(Long id, Long ownerId);
}
