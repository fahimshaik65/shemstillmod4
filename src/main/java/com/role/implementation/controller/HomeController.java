package com.role.implementation.controller;

import com.role.implementation.devicemanagement.service.DeviceService;
import com.role.implementation.model.User;
import com.role.implementation.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private DeviceService deviceService;

    @Autowired
    private UserRepository userRepository;

    // 🌐 PUBLIC LANDING PAGE (NO SIDEBAR)
    @GetMapping("/")
    public String publicHome(Model model, Authentication authentication) {

        // If user is logged in, show quick stats on home page too
        if (authentication != null && authentication.isAuthenticated()) {
            String email = authentication.getName();
            User user = userRepository.findByEmail(email);

            if (user != null) {
                long totalDevices = deviceService.countTotalDevices();
                long activeDevices = deviceService.countActiveDevices();
                long inactiveDevices = totalDevices - activeDevices;

                model.addAttribute("userName", user.getName());
                model.addAttribute("totalDevices", totalDevices);
                model.addAttribute("activeDevices", activeDevices);
                model.addAttribute("inactiveDevices", inactiveDevices);
            }
        }

        return "home"; // home.html (landing page)
    }
}
