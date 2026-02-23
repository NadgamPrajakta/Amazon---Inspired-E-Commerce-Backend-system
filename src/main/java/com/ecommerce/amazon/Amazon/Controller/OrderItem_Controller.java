package com.ecommerce.amazon.Amazon.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.amazon.Amazon.DTO.OrderItemDTO;
import com.ecommerce.amazon.Amazon.Service.OrderItem_Service;

@RestController
@RequestMapping("/order-items")
public class OrderItem_Controller {

    @Autowired
    private OrderItem_Service orderItemService;

    @GetMapping("/order/{orderid}")
    public List<OrderItemDTO> getItemsByOrder(
            @PathVariable int orderid) {

        return orderItemService.getItemsByOrderId(orderid);
    }

  
    @GetMapping("/seller/{sellerid}")
    public List<OrderItemDTO> getItemsBySeller(
            @PathVariable int sellerid) {

        return orderItemService.getItemsBySellerId(sellerid);
    }
}
