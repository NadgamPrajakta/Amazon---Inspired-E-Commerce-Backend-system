package com.ecommerce.amazon.Amazon.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.amazon.Amazon.DTO.SellerResponseDTO;
import com.ecommerce.amazon.Amazon.Entities.Seller;
import com.ecommerce.amazon.Amazon.Exception.BadRequestException;
import com.ecommerce.amazon.Amazon.Exception.ResourceNotFoundException;
import com.ecommerce.amazon.Amazon.Repository.Seller_Repo;

@Service
public class Seller_Service {

    @Autowired
    private Seller_Repo sellerRepo;

    public SellerResponseDTO createSeller(Seller seller) {

        if (seller == null) {
            throw new BadRequestException("Seller data cannot be null");
        }

        if (seller.getShopName() == null || seller.getShopName().isEmpty()) {
            throw new BadRequestException("Shop name is required");
        }

        if (seller.getEmail() == null || seller.getEmail().isEmpty()) {
            throw new BadRequestException("Email is required");
        }

        Seller savedSeller = sellerRepo.save(seller);

        SellerResponseDTO dto = new SellerResponseDTO();
        dto.setSellerid(savedSeller.getSellerid());
        dto.setShopName(savedSeller.getShopName());
        dto.setEmail(savedSeller.getEmail());
        dto.setRating(savedSeller.getRating());

        return dto;
    }

    /* ===========================
       GET SELLER BY ID
       =========================== */
    public SellerResponseDTO getSellerById(int sellerid) {

        Seller seller = sellerRepo.findById(sellerid).orElse(null);

        if (seller == null) {
            throw new ResourceNotFoundException("Seller not found with id: " + sellerid);
        }

        SellerResponseDTO dto = new SellerResponseDTO();
        dto.setSellerid(seller.getSellerid());
        dto.setShopName(seller.getShopName());
        dto.setEmail(seller.getEmail());
        dto.setRating(seller.getRating());

        return dto;
    }
    public List<SellerResponseDTO> getAllSellers() {

        List<Seller> sellers = sellerRepo.findAll();
        List<SellerResponseDTO> responseList = new ArrayList<>();

        for (Seller seller : sellers) {

            SellerResponseDTO dto = new SellerResponseDTO();
            dto.setSellerid(seller.getSellerid());
            dto.setShopName(seller.getShopName());
            dto.setEmail(seller.getEmail());
            dto.setRating(seller.getRating());

            responseList.add(dto);
        }

        return responseList;
    }
}
