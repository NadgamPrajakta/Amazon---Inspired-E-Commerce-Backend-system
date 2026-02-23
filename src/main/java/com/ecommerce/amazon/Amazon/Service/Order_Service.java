package com.ecommerce.amazon.Amazon.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.amazon.Amazon.DTO.*;
import com.ecommerce.amazon.Amazon.Entities.*;
import com.ecommerce.amazon.Amazon.Enum.OrderStatus;
import com.ecommerce.amazon.Amazon.Exception.CartEmptyException;
import com.ecommerce.amazon.Amazon.Exception.ResourceNotFoundException;
import com.ecommerce.amazon.Amazon.Repository.*;

@Service
public class Order_Service {

    @Autowired
    private Order_Repo orderRepo;

    @Autowired
    private Cart_Repo cartRepo;

    @Autowired
    private User_Repo userRepo;

    @Autowired
    private Address_Repo addressRepo;

    /* =================================================
       PLACE ORDER (CART → ORDER)
       ================================================= */
    public OrderResponseDTO placeOrder(int userid, int addid) {

        User user = userRepo.findById(userid).orElse(null);
        if (user == null) {
            throw new ResourceNotFoundException("User not found with id: " + userid);
        }

        Address address = addressRepo.findById(addid).orElse(null);
        if (address == null) {
            throw new ResourceNotFoundException("Address not found with id: " + addid);
        }

        List<Cart> cartItems = cartRepo.findByUserUserid(userid);
        if (cartItems == null || cartItems.isEmpty()) {
            throw new CartEmptyException("Cannot place order. Cart is empty");
        }

        Order_p order = new Order_p();
        order.setUser(user);
        order.setAddress(address);
        order.setStatus(OrderStatus.PLACED);

        List<OrderItem> orderItems = cartItems.stream().map(cart -> {
            OrderItem item = new OrderItem();
            item.setProduct(cart.getProduct());
            item.setSeller(cart.getProduct().getSeller());
            item.setQuantity(cart.getQuantity());
            item.setPrice(cart.getProduct().getPrice());
            item.setOrder(order);
            return item;
        }).collect(Collectors.toList());

        order.setItems(orderItems);

        Order_p savedOrder = orderRepo.save(order);

        // clear cart after successful checkout
        cartRepo.deleteAll(cartItems);

        return buildOrderResponse(savedOrder);
    }

    /* =================================================
       GET ORDER BY ID
       ================================================= */
    public OrderResponseDTO getOrderById(int orderid) {

        Order_p order = orderRepo.findById(orderid).orElse(null);
        if (order == null) {
            throw new ResourceNotFoundException("Order not found with id: " + orderid);
        }

        return buildOrderResponse(order);
    }

    /* =================================================
       UPDATE ORDER STATUS
       ================================================= */
    public OrderResponseDTO updateOrderStatus(int orderid, OrderStatus status) {

        Order_p order = orderRepo.findById(orderid).orElse(null);
        if (order == null) {
            throw new ResourceNotFoundException("Order not found with id: " + orderid);
        }

        order.setStatus(status);
        Order_p updatedOrder = orderRepo.save(order);

        return buildOrderResponse(updatedOrder);
    }

    /* =================================================
       ENTITY → DTO CONVERSION
       ================================================= */
    private OrderResponseDTO buildOrderResponse(Order_p order) {

        OrderResponseDTO dto = new OrderResponseDTO();
        dto.setOrderid(order.getOrderid());
        dto.setStatus(order.getStatus());

        double totalPrice = order.getItems()
                .stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();
        dto.setPrice(totalPrice);

        // USER
        UserResponseDTO userDTO = new UserResponseDTO();
        userDTO.setUserid(order.getUser().getUserid());
        userDTO.setName(order.getUser().getName());
        userDTO.setEmail(order.getUser().getEmail());

        // ADDRESS
        AddressResponseDTO addressDTO = new AddressResponseDTO();
        addressDTO.setAddid(order.getAddress().getAddid());
        addressDTO.setCity(order.getAddress().getCity());
        addressDTO.setState(order.getAddress().getState());
        addressDTO.setPincode(order.getAddress().getPincode());
        addressDTO.setLocality(order.getAddress().getLocality());
        addressDTO.setLandmark(order.getAddress().getLandmark());

        // ORDER ITEMS
        List<OrderItemDTO> itemDTOs = order.getItems().stream().map(item -> {
            OrderItemDTO itemDTO = new OrderItemDTO();
            itemDTO.setProductId(item.getProduct().getProductid());
            itemDTO.setProductName(item.getProduct().getName());
            itemDTO.setSellerName(item.getSeller().getShopName());
            itemDTO.setQuantity(item.getQuantity());
            itemDTO.setPrice(item.getPrice());
            return itemDTO;
        }).collect(Collectors.toList());

        dto.setUser(userDTO);
        dto.setAddress(addressDTO);
        dto.setItems(itemDTOs);

        return dto;
    }
}
