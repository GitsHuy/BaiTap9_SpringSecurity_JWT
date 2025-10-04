package vn.iotstar.springboot3.controller;

import org.springframework.web.bind.annotation.*;
import vn.iotstar.springboot3.entity.UserInfo;
import vn.iotstar.springboot3.service.UserService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/new")
    public String addUser(@RequestBody UserInfo userInfo) {
        return userService.addUser(userInfo);
    }
}