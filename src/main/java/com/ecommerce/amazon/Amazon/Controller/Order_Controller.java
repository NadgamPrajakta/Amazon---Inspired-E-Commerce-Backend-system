package com.ecommerce.amazon.Amazon.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.amazon.Amazon.DTO.OrderResponseDTO;
import com.ecommerce.amazon.Amazon.Enum.OrderStatus;
import com.ecommerce.amazon.Amazon.Service.Order_Service;

@RestController
@RequestMapping("/api/orders")
public class Order_Controller {

    @Autowired
    private Order_Service orderService;
    
    @PostMapping("/place/{userid}/{addid}")
    public OrderResponseDTO placeOrder(
            @PathVariable int userid,
            @PathVariable int addid) {

        return orderService.placeOrder(userid, addid);
    }

    @GetMapping("/{orderid}")
    public OrderResponseDTO getOrderById(
            @PathVariable int orderid) {

        return orderService.getOrderById(orderid);
    }
    
    @PutMapping("/{orderid}/status/{status}")
    public OrderResponseDTO updateOrderStatus(
            @PathVariable int orderid,
            @PathVariable OrderStatus status) {

        return orderService.updateOrderStatus(orderid, status);
    }
}
