package com.example.greennest.plant.service;

import com.example.greennest.garden.GardenNotFoundException;
import com.example.greennest.garden.entity.Garden;
import com.example.greennest.garden.repository.GardenRepository;
import com.example.greennest.plant.PlantNotFoundException;
import com.example.greennest.plant.dto.PlantDto;
import com.example.greennest.plant.dto.PlantForm;
import com.example.greennest.plant.entity.Plant;
import com.example.greennest.plant.repository.PlantRepository;
import com.example.greennest.storage.PlantPhotoStorageService;
import com.example.greennest.user.User;
import com.example.greennest.user.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PlantService {
    private final PlantRepository plantRepository;
    private final GardenRepository gardenRepository;
    private final UserRepository userRepository;
    private final PlantPhotoStorageService photoStorageService;

    public PlantService(PlantRepository plantRepository, GardenRepository gardenRepository,
                        UserRepository userRepository, PlantPhotoStorageService photoStorageService) {
        this.plantRepository = plantRepository;
        this.gardenRepository = gardenRepository;
        this.userRepository = userRepository;
        this.photoStorageService = photoStorageService;
    }

    @Transactional(readOnly = true)
    public List<PlantDto> findAllForGarden(Long gardenId, String email) {
        User owner = findUserByEmail(email);
        findOwnedGarden(gardenId, owner);
        return plantRepository.findAllByGarden_IdAndGarden_Owner_IdOrderByNameAsc(gardenId, owner.getId())
                .stream().map(PlantDto::from).toList();
    }

    @Transactional(readOnly = true)
    public PlantDto findForUser(Long gardenId, Long plantId, String email) {
        User owner = findUserByEmail(email);
        findOwnedGarden(gardenId, owner);
        return PlantDto.from(findOwnedPlant(plantId, gardenId, owner));
    }

    @Transactional
    public Long createForGarden(Long gardenId, PlantForm form, String email) {
        User owner = findUserByEmail(email);
        Garden garden = findOwnedGarden(gardenId, owner);
        String photoFilename = photoStorageService.store(form.getPhoto());
        Plant plant = new Plant(form.getName().trim(), form.getSpecies().trim(),
                form.getLocation().trim(), form.getHealthStatus(),
                form.getPlantedOrPurchasedOn(), photoFilename, garden);
        return plantRepository.save(plant).getId();
    }

    @Transactional
    public void updateForGarden(Long gardenId, Long plantId, PlantForm form, String email) {
        User owner = findUserByEmail(email);
        findOwnedGarden(gardenId, owner);
        Plant plant = findOwnedPlant(plantId, gardenId, owner);
        String oldPhoto = plant.getPhotoFilename();
        String newPhoto = photoStorageService.store(form.getPhoto());
        plant.updateDetails(form.getName().trim(), form.getSpecies().trim(),
                form.getLocation().trim(), form.getHealthStatus(),
                form.getPlantedOrPurchasedOn(), newPhoto == null ? oldPhoto : newPhoto);
        if (newPhoto != null && oldPhoto != null) photoStorageService.delete(oldPhoto);
    }

    @Transactional
    public void deleteFromGarden(Long gardenId, Long plantId, String email) {
        User owner = findUserByEmail(email);
        findOwnedGarden(gardenId, owner);
        Plant plant = findOwnedPlant(plantId, gardenId, owner);
        plantRepository.delete(plant);
        photoStorageService.delete(plant.getPhotoFilename());
    }

    private User findUserByEmail(String email) {
        return userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new IllegalStateException(
                        "Utilizatorul autentificat nu există în baza de date."));
    }

    private Garden findOwnedGarden(Long gardenId, User owner) {
        return gardenRepository.findByIdAndOwner_Id(gardenId, owner.getId())
                .orElseThrow(GardenNotFoundException::new);
    }

    private Plant findOwnedPlant(Long plantId, Long gardenId, User owner) {
        return plantRepository.findByIdAndGarden_IdAndGarden_Owner_Id(plantId, gardenId, owner.getId())
                .orElseThrow(PlantNotFoundException::new);
    }
}
