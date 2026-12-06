package com.example.greennest.care.repository;

import com.example.greennest.care.entity.CareActivity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CareActivityRepository extends JpaRepository<CareActivity, Long> {
    List<CareActivity> findAllByPlant_IdAndPlant_Garden_Owner_IdAndCompletedAtIsNullOrderByPlannedAtAsc(
            Long plantId, Long ownerId);

    List<CareActivity> findAllByPlant_IdAndPlant_Garden_Owner_IdAndCompletedAtIsNotNullOrderByCompletedAtDesc(
            Long plantId, Long ownerId);

    List<CareActivity> findAllByPlant_Garden_Owner_IdAndCompletedAtIsNullOrderByPlannedAtAsc(Long ownerId);

    Optional<CareActivity> findByIdAndPlant_IdAndPlant_Garden_Owner_Id(
            Long activityId, Long plantId, Long ownerId);
}
