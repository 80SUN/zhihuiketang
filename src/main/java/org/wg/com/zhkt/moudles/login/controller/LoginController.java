package org.wg.com.zhkt.moudles.login.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class LoginController {
    @GetMapping("/login")
    public String login(HttpServletRequest request){
        return "哈皮乌龟";
    }
}
