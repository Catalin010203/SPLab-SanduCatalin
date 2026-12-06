package com.example.greennest.care.service;

import com.example.greennest.care.dto.CareActivityDto;
import com.example.greennest.care.dto.CareActivityEditForm;
import com.example.greennest.care.dto.CareActivityForm;
import com.example.greennest.care.entity.CareActivity;
import com.example.greennest.care.repository.CareActivityRepository;
import com.example.greennest.plant.PlantNotFoundException;
import com.example.greennest.plant.entity.Plant;
import com.example.greennest.plant.repository.PlantRepository;
import com.example.greennest.user.User;
import com.example.greennest.user.UserRepository;
import java.time.LocalDateTime;
import org.springframework.data.domain.PageRequest;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CareActivityService {
    private final CareActivityRepository careActivityRepository;
    private final PlantRepository plantRepository;
    private final UserRepository userRepository;

    public CareActivityService(CareActivityRepository careActivityRepository,
                               PlantRepository plantRepository, UserRepository userRepository) {
        this.careActivityRepository = careActivityRepository;
        this.plantRepository = plantRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<CareActivityDto> findUpcoming(Long gardenId, Long plantId, String email) {
        User owner = findUser(email);
        findOwnedPlant(gardenId, plantId, owner);
        return careActivityRepository
                .findAllByPlant_IdAndPlant_Garden_Owner_IdAndCompletedAtIsNullOrderByPlannedAtAsc(
                        plantId, owner.getId())
                .stream().map(CareActivityDto::from).toList();
    }

    @Transactional(readOnly = true)
    public List<CareActivityDto> findHistory(Long gardenId, Long plantId, String email) {
        User owner = findUser(email);
        findOwnedPlant(gardenId, plantId, owner);
        return careActivityRepository
                .findAllByPlant_IdAndPlant_Garden_Owner_IdAndCompletedAtIsNotNullOrderByCompletedAtDesc(
                        plantId, owner.getId())
                .stream().map(CareActivityDto::from).toList();
    }

    @Transactional(readOnly = true)
    public List<CareActivityDto> findNextForUser(String email) {
        User owner = findUser(email);
        return careActivityRepository
                .findAllByPlant_Garden_Owner_IdAndCompletedAtIsNullOrderByPlannedAtAsc(owner.getId())
                .stream().limit(5).map(CareActivityDto::from).toList();
    }

    @Transactional
    public void schedule(Long gardenId, Long plantId, CareActivityForm form, String email) {
        User owner = findUser(email);
        Plant plant = findOwnedPlant(gardenId, plantId, owner);
        careActivityRepository.save(new CareActivity(form.getType(), form.getPlannedAt(),
                normalizeNotes(form.getNotes()), plant));
    }

    @Transactional(readOnly = true)
    public CareActivityDto findForEdit(Long gardenId, Long plantId, Long activityId, String email) {
        User owner = findUser(email);
        return CareActivityDto.from(findOwnedActivity(gardenId, plantId, activityId, owner));
    }

    @Transactional
    public void update(Long gardenId, Long plantId, Long activityId,
                       CareActivityEditForm form, String email) {
        User owner = findUser(email);
        CareActivity activity = findOwnedActivity(gardenId, plantId, activityId, owner);
        activity.updateDetails(form.getType(), form.getPlannedAt(), normalizeNotes(form.getNotes()));
    }

    @Transactional
    public void markCompleted(Long gardenId, Long plantId, Long activityId, String email) {
        User owner = findUser(email);
        CareActivity activity = findOwnedActivity(gardenId, plantId, activityId, owner);
        activity.markCompleted(LocalDateTime.now());
    }

    @Transactional
    public void delete(Long gardenId, Long plantId, Long activityId, String email) {
        User owner = findUser(email);
        careActivityRepository.delete(findOwnedActivity(gardenId, plantId, activityId, owner));
    }

    private User findUser(String email) {
        return userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new IllegalStateException("Utilizatorul autentificat nu există în baza de date."));
    }

    private Plant findOwnedPlant(Long gardenId, Long plantId, User owner) {
        return plantRepository.findByIdAndGarden_IdAndGarden_Owner_Id(plantId, gardenId, owner.getId())
                .orElseThrow(PlantNotFoundException::new);
    }

    private CareActivity findOwnedActivity(Long gardenId, Long plantId, Long activityId, User owner) {
        findOwnedPlant(gardenId, plantId, owner);
        return careActivityRepository.findByIdAndPlant_IdAndPlant_Garden_Owner_Id(
                        activityId, plantId, owner.getId())
                .orElseThrow(PlantNotFoundException::new);
    }

    private String normalizeNotes(String notes) {
        return notes == null || notes.isBlank() ? null : notes.trim();
    }
}





