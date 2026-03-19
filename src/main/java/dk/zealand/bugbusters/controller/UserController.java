package dk.zealand.bugbusters.controller;

import dk.zealand.bugbusters.model.RegisterUserModel;

import dk.zealand.bugbusters.services.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/simple_register")
    public String simpleRegister(Model model) {
        model.addAttribute("user", new RegisterUserModel());
        return "simple_register";
    }

    @PostMapping("/simple_register/success")
    public String handleSimpleRegister(@ModelAttribute("user") RegisterUserModel registerUser, Model model) {
        userService.validationChoice(
                "simple",
                registerUser.getEmail(),
                registerUser.getPassword(),
                registerUser.getUsername()
        );

        model.addAttribute("username", registerUser.getUsername());
        model.addAttribute("email", registerUser.getEmail());
        return "success";
    }

    @GetMapping("/strict_register")
    public String strictRegister(Model model) {
        model.addAttribute("user", new RegisterUserModel());
        return "strict_register";
    }

    @PostMapping("/strict_register/success")
    public String handleStrictRegister(@ModelAttribute("user") RegisterUserModel registerUser, Model model) {
        userService.validationChoice(
                "strict",
                registerUser.getEmail(),
                registerUser.getPassword(),
                registerUser.getUsername()
        );

        model.addAttribute("username", registerUser.getUsername());
        model.addAttribute("email", registerUser.getEmail());
        return "success";
    }

    @GetMapping("/error")
    public String error() {
        return "error";
    }
}