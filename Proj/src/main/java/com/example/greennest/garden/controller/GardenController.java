package com.example.greennest.garden.controller;

import com.example.greennest.garden.dto.GardenDto;
import com.example.greennest.garden.dto.GardenForm;
import com.example.greennest.garden.service.GardenService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/gardens")
public class GardenController {
    private final GardenService gardenService;

    public GardenController(GardenService gardenService) {
        this.gardenService = gardenService;
    }

    @GetMapping
    public String list(Authentication authentication, Model model) {
        model.addAttribute("gardens", gardenService.findAllForUser(authentication.getName()));
        model.addAttribute("accountEmail", authentication.getName());
        return "gardens/list";
    }

    @GetMapping("/new")
    public String newGarden(Authentication authentication, Model model) {
        model.addAttribute("form", new GardenForm());
        model.addAttribute("editing", false);
        model.addAttribute("accountEmail", authentication.getName());
        return "gardens/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("form") GardenForm form,
                         BindingResult bindingResult,
                         Authentication authentication,
                         Model model) {
        model.addAttribute("editing", false);
        model.addAttribute("accountEmail", authentication.getName());
        if (bindingResult.hasErrors()) {
            return "gardens/form";
        }
        gardenService.createForUser(form, authentication.getName());
        return "redirect:/gardens";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id, Authentication authentication, Model model) {
        GardenDto garden = gardenService.findForUser(id, authentication.getName());
        model.addAttribute("form", new GardenForm(garden.getName(), garden.getLocation(), garden.getDescription()));
        model.addAttribute("editing", true);
        model.addAttribute("gardenId", id);
        model.addAttribute("accountEmail", authentication.getName());
        return "gardens/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("form") GardenForm form,
                         BindingResult bindingResult,
                         Authentication authentication,
                         Model model) {
        model.addAttribute("editing", true);
        model.addAttribute("gardenId", id);
        model.addAttribute("accountEmail", authentication.getName());
        if (bindingResult.hasErrors()) {
            return "gardens/form";
        }
        gardenService.updateForUser(id, form, authentication.getName());
        return "redirect:/gardens";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, Authentication authentication) {
        gardenService.deleteForUser(id, authentication.getName());
        return "redirect:/gardens";
    }
}
