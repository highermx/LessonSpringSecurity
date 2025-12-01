package com.iprody.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/basic/{id}")
    public String basicUser(@PathVariable Long id, Model model) {
        model.addAttribute("user", userService.getBasicUserById(id));
        return "basic-user-by-id";
    }
}
