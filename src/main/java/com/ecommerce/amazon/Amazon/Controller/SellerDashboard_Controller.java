package com.ecommerce.amazon.Amazon.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.amazon.Amazon.DTO.SellerOrderDTO;
import com.ecommerce.amazon.Amazon.Service.SellerDashboard_Service;

@RestController
@RequestMapping("/seller/dashboard")
public class SellerDashboard_Controller {

    @Autowired
    private SellerDashboard_Service sellerDashboardService;

    @GetMapping("/{sellerid}/orders")
    public List<SellerOrderDTO> getSellerOrders(
            @PathVariable int sellerid) {

        return sellerDashboardService.getSellerOrders(sellerid);
    }
}
