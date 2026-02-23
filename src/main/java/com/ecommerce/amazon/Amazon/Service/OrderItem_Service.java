package com.ecommerce.amazon.Amazon.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.amazon.Amazon.DTO.OrderItemDTO;
import com.ecommerce.amazon.Amazon.Entities.OrderItem;
import com.ecommerce.amazon.Amazon.Exception.ResourceNotFoundException;
import com.ecommerce.amazon.Amazon.Repository.OrderItem_Repo;

@Service
public class OrderItem_Service {

    @Autowired
    private OrderItem_Repo orderItemRepo;
    
    public List<OrderItemDTO> getItemsByOrderId(int orderid) {

        List<OrderItem> items = orderItemRepo.findByOrderOrderid(orderid);

        if (items == null || items.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No order items found for order id: " + orderid);
        }

        List<OrderItemDTO> dtoList = new ArrayList<>();

        for (OrderItem item : items) {

            OrderItemDTO dto = new OrderItemDTO();
            dto.setOrderItemId(item.getOrderItemId());
            dto.setQuantity(item.getQuantity());
            dto.setPrice(item.getPrice());

            dto.setProductId(item.getProduct().getProductid());
            dto.setProductName(item.getProduct().getName());

            dto.setSellerId(item.getSeller().getSellerid());
            dto.setSellerName(item.getSeller().getShopName());

            dtoList.add(dto);
        }

        return dtoList;
    }

    public List<OrderItemDTO> getItemsBySellerId(int sellerid) {

        List<OrderItem> items = orderItemRepo.findBySellerSellerid(sellerid);

        if (items == null || items.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No order items found for seller id: " + sellerid);
        }

        List<OrderItemDTO> dtoList = new ArrayList<>();

        for (OrderItem item : items) {

            OrderItemDTO dto = new OrderItemDTO();
            dto.setOrderItemId(item.getOrderItemId());
            dto.setQuantity(item.getQuantity());
            dto.setPrice(item.getPrice());

            dto.setProductId(item.getProduct().getProductid());
            dto.setProductName(item.getProduct().getName());

            dto.setSellerId(item.getSeller().getSellerid());
            dto.setSellerName(item.getSeller().getShopName());

            dtoList.add(dto);
        }

        return dtoList;
    }
}
