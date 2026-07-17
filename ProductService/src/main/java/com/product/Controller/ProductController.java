package com.product.Controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product")
public class ProductController {
    @PostMapping("/add")
    public String addProduct(Authentication authentication){
        return "authorised "+authentication.getName();
    }
    @GetMapping("/test")
    public String test(Authentication authentication) {

        return authentication.getAuthorities().toString();
    }
}
