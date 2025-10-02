package vn.hoidanit.laptopshop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import vn.hoidanit.laptopshop.domain.User;
import vn.hoidanit.laptopshop.service.UserService;

import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @RequestMapping("/")
    public String getHomePage(Model model) {
        String test = this.userService.handleHello();
        model.addAttribute("eric", test);
        model.addAttribute("namnam", "from controller with model");
        return "hello";
    }

    @RequestMapping("/admin/user") // method GET ( lay data thi dung get , truyen data thi dung post)
    public String getUserPage(Model model) {
        String test = this.userService.handleHello();
        model.addAttribute("newUser", new User());
        model.addAttribute("namnam", "from controller with model");
        return "admin/user/create";
    }

    @RequestMapping(value = "/admin/user/Create", method = RequestMethod.POST) // method GET ( lay data thi dung get ,
                                                                               // truyen data thi dung post)
    public String createUserPage(Model model) {
        String test = this.userService.handleHello();
        System.out.println("run here");
        return "hello";
    }

}
