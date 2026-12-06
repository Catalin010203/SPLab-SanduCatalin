package com.example.greennest.care.controller;

import com.example.greennest.care.dto.CareActivityForm;
import com.example.greennest.care.entity.CareActivityType;
import com.example.greennest.care.service.CareActivityService;
import com.example.greennest.garden.dto.GardenDto;
import com.example.greennest.garden.service.GardenService;
import com.example.greennest.plant.dto.PlantDto;
import com.example.greennest.plant.service.PlantService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/gardens/{gardenId}/plants/{plantId}/care")
public class CareActivityController {
    private final CareActivityService careActivityService;
    private final GardenService gardenService;
    private final PlantService plantService;

    public CareActivityController(CareActivityService careActivityService,
                                  GardenService gardenService, PlantService plantService) {
        this.careActivityService = careActivityService;
        this.gardenService = gardenService;
        this.plantService = plantService;
    }

    @GetMapping
    public String page(@PathVariable Long gardenId, @PathVariable Long plantId,
                       Authentication authentication, Model model) {
        populatePage(gardenId, plantId, authentication, model);
        return "care/list";
    }

    @PostMapping
    public String schedule(@PathVariable Long gardenId, @PathVariable Long plantId,
                           @Valid @ModelAttribute("form") CareActivityForm form,
                           BindingResult bindingResult, Authentication authentication, Model model) {
        if (bindingResult.hasErrors()) {
            populatePage(gardenId, plantId, authentication, model);
            return "care/list";
        }
        careActivityService.schedule(gardenId, plantId, form, authentication.getName());
        return careUrl(gardenId, plantId) + "#upcoming";
    }

    @PostMapping("/{activityId}/complete")
    public String complete(@PathVariable Long gardenId, @PathVariable Long plantId,
                           @PathVariable Long activityId, Authentication authentication) {
        careActivityService.markCompleted(gardenId, plantId, activityId, authentication.getName());
        return careUrl(gardenId, plantId) + "#history";
    }

    @PostMapping("/{activityId}/delete")
    public String delete(@PathVariable Long gardenId, @PathVariable Long plantId,
                         @PathVariable Long activityId, Authentication authentication) {
        careActivityService.delete(gardenId, plantId, activityId, authentication.getName());
        return "redirect:" + careUrl(gardenId, plantId) + "#upcoming";
    }

    private void populatePage(Long gardenId, Long plantId, Authentication authentication, Model model) {
        String email = authentication.getName();
        GardenDto garden = gardenService.findForUser(gardenId, email);
        PlantDto plant = plantService.findForUser(gardenId, plantId, email);
        model.addAttribute("garden", garden);
        model.addAttribute("plant", plant);
        model.addAttribute("accountEmail", email);
        model.addAttribute("form", model.containsAttribute("form") ? model.getAttribute("form") : new CareActivityForm());
        model.addAttribute("activityTypes", CareActivityType.values());
        model.addAttribute("upcomingActivities", careActivityService.findUpcoming(gardenId, plantId, email));
        model.addAttribute("historyActivities", careActivityService.findHistory(gardenId, plantId, email));
    }

    private String careUrl(Long gardenId, Long plantId) {
        return "redirect:/gardens/" + gardenId + "/plants/" + plantId + "/care";
    }
}
