package com.example.greennest.plant.controller;

import com.example.greennest.garden.dto.GardenDto;
import com.example.greennest.garden.service.GardenService;
import com.example.greennest.plant.dto.PlantDto;
import com.example.greennest.plant.dto.PlantForm;
import com.example.greennest.plant.entity.PlantHealthStatus;
import com.example.greennest.plant.service.PlantService;
import com.example.greennest.storage.InvalidPlantPhotoException;
import com.example.greennest.storage.PlantPhotoStorageException;
import com.example.greennest.storage.PlantPhotoStorageService;
import jakarta.validation.Valid;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@Controller
@RequestMapping("/gardens/{gardenId}/plants")
public class PlantController {
    private final PlantService plantService;
    private final GardenService gardenService;
    private final PlantPhotoStorageService photoStorageService;

    public PlantController(PlantService plantService, GardenService gardenService,
                           PlantPhotoStorageService photoStorageService) {
        this.plantService = plantService;
        this.gardenService = gardenService;
        this.photoStorageService = photoStorageService;
    }

    @GetMapping
    public String list(@PathVariable Long gardenId, Authentication authentication, Model model) {
        addGarden(model, gardenId, authentication);
        model.addAttribute("plants", plantService.findAllForGarden(gardenId, authentication.getName()));
        return "plants/list";
    }

    @GetMapping("/new")
    public String newPlant(@PathVariable Long gardenId, Authentication authentication, Model model) {
        addGarden(model, gardenId, authentication);
        model.addAttribute("form", new PlantForm());
        model.addAttribute("editing", false);
        model.addAttribute("healthStatuses", PlantHealthStatus.values());
        return "plants/form";
    }

    @PostMapping
    public String create(@PathVariable Long gardenId,
                         @Valid @ModelAttribute("form") PlantForm form,
                         BindingResult bindingResult,
                         Authentication authentication,
                         Model model) {
        addGarden(model, gardenId, authentication);
        model.addAttribute("editing", false);
        model.addAttribute("healthStatuses", PlantHealthStatus.values());
        if (bindingResult.hasErrors()) return "plants/form";
        try {
            plantService.createForGarden(gardenId, form, authentication.getName());
        } catch (InvalidPlantPhotoException exception) {
            bindingResult.rejectValue("photo", "photo.invalid", exception.getMessage());
            return "plants/form";
        }
        return "redirect:/gardens/" + gardenId + "/plants";
    }

    @GetMapping("/{plantId}")
    public String detail(@PathVariable Long gardenId, @PathVariable Long plantId,
                         Authentication authentication, Model model) {
        addGarden(model, gardenId, authentication);
        model.addAttribute("plant", plantService.findForUser(gardenId, plantId, authentication.getName()));
        return "plants/detail";
    }

    @GetMapping("/{plantId}/photo")
    public ResponseEntity<Resource> photo(@PathVariable Long gardenId, @PathVariable Long plantId,
                                          Authentication authentication) {
        PlantDto plant = plantService.findForUser(gardenId, plantId, authentication.getName());
        if (!plant.hasPhoto()) return ResponseEntity.notFound().build();
        try {
            Resource image = photoStorageService.load(plant.getPhotoFilename());
            return ResponseEntity.ok()
                    .header(HttpHeaders.CACHE_CONTROL, "private, max-age=3600")
                    .contentType(photoStorageService.mediaType(plant.getPhotoFilename()))
                    .body(image);
        } catch (PlantPhotoStorageException exception) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Fotografia nu a fost găsită.");
        }
    }

    @GetMapping("/{plantId}/edit")
    public String edit(@PathVariable Long gardenId, @PathVariable Long plantId,
                       Authentication authentication, Model model) {
        addGarden(model, gardenId, authentication);
        PlantDto plant = plantService.findForUser(gardenId, plantId, authentication.getName());
        model.addAttribute("form", toForm(plant));
        model.addAttribute("plant", plant);
        model.addAttribute("editing", true);
        model.addAttribute("healthStatuses", PlantHealthStatus.values());
        return "plants/form";
    }

    @PostMapping("/{plantId}")
    public String update(@PathVariable Long gardenId, @PathVariable Long plantId,
                         @Valid @ModelAttribute("form") PlantForm form,
                         BindingResult bindingResult,
                         Authentication authentication,
                         Model model) {
        addGarden(model, gardenId, authentication);
        model.addAttribute("plant", plantService.findForUser(gardenId, plantId, authentication.getName()));
        model.addAttribute("editing", true);
        model.addAttribute("healthStatuses", PlantHealthStatus.values());
        if (bindingResult.hasErrors()) return "plants/form";
        try {
            plantService.updateForGarden(gardenId, plantId, form, authentication.getName());
        } catch (InvalidPlantPhotoException exception) {
            bindingResult.rejectValue("photo", "photo.invalid", exception.getMessage());
            return "plants/form";
        }
        return "redirect:/gardens/" + gardenId + "/plants/" + plantId;
    }

    @PostMapping("/{plantId}/delete")
    public String delete(@PathVariable Long gardenId, @PathVariable Long plantId,
                         Authentication authentication) {
        plantService.deleteFromGarden(gardenId, plantId, authentication.getName());
        return "redirect:/gardens/" + gardenId + "/plants";
    }

    private void addGarden(Model model, Long gardenId, Authentication authentication) {
        GardenDto garden = gardenService.findForUser(gardenId, authentication.getName());
        model.addAttribute("garden", garden);
        model.addAttribute("accountEmail", authentication.getName());
    }

    private PlantForm toForm(PlantDto plant) {
        PlantForm form = new PlantForm();
        form.setName(plant.getName());
        form.setSpecies(plant.getSpecies());
        form.setLocation(plant.getLocation());
        form.setHealthStatus(plant.getHealthStatus());
        form.setPlantedOrPurchasedOn(plant.getPlantedOrPurchasedOn());
        return form;
    }
}
