package com.ecommerce.amazon.Amazon.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.amazon.Amazon.DTO.CartResponseDTO;
import com.ecommerce.amazon.Amazon.Entities.Cart;
import com.ecommerce.amazon.Amazon.Entities.Product;
import com.ecommerce.amazon.Amazon.Entities.User;
import com.ecommerce.amazon.Amazon.Exception.BadRequestException;
import com.ecommerce.amazon.Amazon.Exception.ResourceNotFoundException;
import com.ecommerce.amazon.Amazon.Repository.Cart_Repo;
import com.ecommerce.amazon.Amazon.Repository.Product_Repo;
import com.ecommerce.amazon.Amazon.Repository.User_Repo;

@Service
public class Cart_Service {

    @Autowired
    private Cart_Repo cartRepo;

    @Autowired
    private User_Repo userRepo;

    @Autowired
    private Product_Repo productRepo;

    public CartResponseDTO addToCart(int userid, int productid, int qty) {

        if (qty <= 0) {
            throw new BadRequestException("Quantity must be greater than zero");
        }

        User user = userRepo.findById(userid).orElse(null);
        if (user == null) {
            throw new ResourceNotFoundException("User not found with id: " + userid);
        }

        Product product = productRepo.findById(productid).orElse(null);
        if (product == null) {
            throw new ResourceNotFoundException("Product not found with id: " + productid);
        }

        Cart cart = new Cart();
        cart.setUser(user);
        cart.setProduct(product);
        cart.setQuantity(qty);

        Cart savedCart = cartRepo.save(cart);

        CartResponseDTO dto = new CartResponseDTO();
        dto.setCartid(savedCart.getCartid());
        dto.setProductid(product.getProductid());
        dto.setProductName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setQuantity(savedCart.getQuantity());

        return dto;
    }
}
