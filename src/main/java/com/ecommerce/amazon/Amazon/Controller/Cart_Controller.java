package com.ecommerce.amazon.Amazon.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.amazon.Amazon.DTO.CartResponseDTO;
import com.ecommerce.amazon.Amazon.Service.Cart_Service;

@RestController
@RequestMapping("/cart")
public class Cart_Controller {

    @Autowired
    private Cart_Service cartService;

    @PostMapping("/add/{userid}/{productid}")
    public CartResponseDTO add(
            @PathVariable int userid,
            @PathVariable int productid,
            @RequestParam int qty) {

        return cartService.addToCart(userid, productid, qty);
    }
}
