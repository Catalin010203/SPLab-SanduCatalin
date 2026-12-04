package com.example.greennest.garden.service;

import com.example.greennest.garden.GardenNotFoundException;
import com.example.greennest.garden.dto.GardenDto;
import com.example.greennest.garden.dto.GardenForm;
import com.example.greennest.garden.entity.Garden;
import com.example.greennest.garden.repository.GardenRepository;
import com.example.greennest.user.User;
import com.example.greennest.user.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GardenService {
    private final GardenRepository gardenRepository;
    private final UserRepository userRepository;

    public GardenService(GardenRepository gardenRepository, UserRepository userRepository) {
        this.gardenRepository = gardenRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<GardenDto> findAllForUser(String email) {
        User owner = findUserByEmail(email);
        return gardenRepository.findAllByOwner_IdOrderByNameAsc(owner.getId())
                .stream().map(GardenDto::from).toList();
    }

    @Transactional(readOnly = true)
    public GardenDto findForUser(Long gardenId, String email) {
        User owner = findUserByEmail(email);
        return GardenDto.from(findOwnedGarden(gardenId, owner));
    }

    @Transactional
    public void createForUser(GardenForm form, String email) {
        User owner = findUserByEmail(email);
        gardenRepository.save(new Garden(form.getName().trim(), form.getLocation().trim(),
                normalizeDescription(form.getDescription()), owner));
    }

    @Transactional
    public void updateForUser(Long gardenId, GardenForm form, String email) {
        User owner = findUserByEmail(email);
        Garden garden = findOwnedGarden(gardenId, owner);
        garden.updateDetails(form.getName().trim(), form.getLocation().trim(),
                normalizeDescription(form.getDescription()));
    }

    @Transactional
    public void deleteForUser(Long gardenId, String email) {
        User owner = findUserByEmail(email);
        gardenRepository.delete(findOwnedGarden(gardenId, owner));
    }

    private User findUserByEmail(String email) {
        return userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new IllegalStateException("Utilizatorul autentificat nu există în baza de date."));
    }

    private Garden findOwnedGarden(Long gardenId, User owner) {
        return gardenRepository.findByIdAndOwner_Id(gardenId, owner.getId())
                .orElseThrow(GardenNotFoundException::new);
    }

    private String normalizeDescription(String description) {
        return description == null || description.isBlank() ? null : description.trim();
    }
}
