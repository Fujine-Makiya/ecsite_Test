package jp.co.sss.cytech.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jp.co.sss.cytech.mapper.UserMapper;
import jp.co.sss.cytech.model.User;
import jp.co.sss.cytech.service.ProductService;

@Controller
@RequestMapping("/mypage")
public class MypageController {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private ProductService productService;

    @GetMapping
    public String show(Authentication auth, Model model) {
        User user = userMapper.findByEmail(auth.getName());
        model.addAttribute("user", user);
        model.addAttribute("categories", productService.findAllCategories());
        return "mypage";
    }
}