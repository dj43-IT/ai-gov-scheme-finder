package dj.example.aischeme.controller;

import dj.example.aischeme.entity.User;
import dj.example.aischeme.model.Scheme;
import dj.example.aischeme.repository.UserRepository;
import dj.example.aischeme.service.SchemeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SchemeService schemeService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String username,
                               @RequestParam String password,
                               Model model) {

        User existingUser = userRepository.findByUsername(username);

        if (existingUser != null) {
            model.addAttribute("error", "Username already exists");
            return "register";
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        userRepository.save(user);

        model.addAttribute("message", "Registration successful. Please login.");
        return "login";
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String username,
                            @RequestParam String password,
                            Model model) {

        User user = userRepository.findByUsername(username);

        if (user != null && user.getPassword().equals(password)) {
            model.addAttribute("username", user.getUsername());
            return "profile";
        } else {
            model.addAttribute("error", "Invalid username or password");
            return "login";
        }
    }

    @PostMapping("/saveProfile")
    public String saveProfile(@RequestParam String username,
                              @RequestParam String name,
                              @RequestParam int age,
                              @RequestParam String gender,
                              @RequestParam String occupation,
                              @RequestParam double income,
                              @RequestParam String state,
                              @RequestParam String category,
                              @RequestParam(defaultValue = "false") boolean disabled,
                              @RequestParam(defaultValue = "false") boolean student,
                              @RequestParam(defaultValue = "false") boolean farmer,
                              Model model) {

        User user = userRepository.findByUsername(username);

        if (user != null) {
            user.setName(name);
            user.setAge(age);
            user.setGender(gender);
            user.setOccupation(occupation);
            user.setIncome(income);
            user.setState(state);
            user.setCategory(category);
            user.setDisabled(disabled);
            user.setStudent(student);
            user.setFarmer(farmer);

            userRepository.save(user);

            return "redirect:/dashboard?username=" + user.getUsername();
        } else {
            model.addAttribute("error", "User not found. Please login again.");
            return "login";
        }
    }

    @GetMapping("/dashboard")
    public String showDashboard(@RequestParam String username, Model model) {
        User user = userRepository.findByUsername(username);

        if (user != null) {
            List<Scheme> recommendedSchemes = schemeService.getRecommendedSchemes(user);

            model.addAttribute("user", user);
            model.addAttribute("schemes", recommendedSchemes);

            return "dashboard";
        } else {
            model.addAttribute("error", "User not found. Please login again.");
            return "login";
        }
    }

    @GetMapping("/logout")
    public String logout() {
        return "redirect:/";
    }

}