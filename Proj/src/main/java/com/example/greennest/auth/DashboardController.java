package com.example.greennest.auth;

import com.example.greennest.care.service.CareActivityService;
import com.example.greennest.user.User;
import com.example.greennest.user.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
    private final UserRepository userRepository;
    private final CareActivityService careActivityService;

    public DashboardController(UserRepository userRepository, CareActivityService careActivityService) {
        this.userRepository = userRepository;
        this.careActivityService = careActivityService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        User user = userRepository.findByEmailIgnoreCase(authentication.getName())
                .orElseThrow(() -> new IllegalStateException(
                        "Utilizatorul autentificat nu există în baza de date."
                ));
        model.addAttribute("name", user.getName());
        model.addAttribute("email", user.getEmail());
        model.addAttribute("upcomingActivities", careActivityService.findNextForUser(user.getEmail()));
        return "dashboard";
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }
}
