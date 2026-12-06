package com.example.greennest.plant.repository;

import com.example.greennest.plant.entity.Plant;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlantRepository extends JpaRepository<Plant, Long> {
    List<Plant> findAllByGarden_IdAndGarden_Owner_IdOrderByNameAsc(Long gardenId, Long ownerId);
    Optional<Plant> findByIdAndGarden_IdAndGarden_Owner_Id(Long plantId, Long gardenId, Long ownerId);
}
