package com.ecommerce.amazon.Amazon.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.amazon.Amazon.DTO.SellerOrderDTO;
import com.ecommerce.amazon.Amazon.Entities.OrderItem;
import com.ecommerce.amazon.Amazon.Repository.OrderItem_Repo;

@Service
public class SellerDashboard_Service {

    @Autowired
    private OrderItem_Repo orderItemRepo;

    public List<SellerOrderDTO> getSellerOrders(int sellerid) {

        List<OrderItem> items =
                orderItemRepo.findBySellerSellerid(sellerid);

        return items.stream().map(item -> {

            SellerOrderDTO dto = new SellerOrderDTO();
            dto.setOrderId(item.getOrder().getOrderid());
            dto.setProductName(item.getProduct().getName());
            dto.setQuantity(item.getQuantity());
            dto.setPrice(item.getPrice());

            dto.setUserId(item.getOrder().getUser().getUserid());
            dto.setUserName(item.getOrder().getUser().getName());

            dto.setStatus(item.getOrder().getStatus());

            return dto;

        }).collect(Collectors.toList());
    }
}
