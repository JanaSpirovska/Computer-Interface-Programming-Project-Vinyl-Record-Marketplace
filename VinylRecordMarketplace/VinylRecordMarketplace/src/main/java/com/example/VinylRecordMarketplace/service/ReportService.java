package com.example.VinylRecordMarketplace.service;

import com.example.VinylRecordMarketplace.dto.SalesByGenreDTO;
import com.example.VinylRecordMarketplace.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportService {

    @Autowired
    private OrderRepository orderRepository;

    public Page<SalesByGenreDTO> getSalesByGenreReport(Pageable pageable) {
        return orderRepository.getSalesByGenreReport(pageable);
    }
}
