package org.example.Mapping;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class denglu {
    @GetMapping("/denglu")
    public String denglu1(String zhanghao, Integer mima) {
        if (zhanghao.equals("Nne") && mima == 163021) {
            System.out.println("登录成功");
            return "redirect:/Nne/ispig";
        }
        return "redirect:/index.html";
    }
}
