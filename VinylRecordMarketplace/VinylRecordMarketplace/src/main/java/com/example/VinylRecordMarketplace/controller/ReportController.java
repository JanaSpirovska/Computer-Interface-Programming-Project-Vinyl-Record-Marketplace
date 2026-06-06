package com.example.VinylRecordMarketplace.controller;

import com.example.VinylRecordMarketplace.dto.SalesByGenreDTO;
import com.example.VinylRecordMarketplace.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ReportController {
    @Autowired
    private ReportService reportService;


    @GetMapping("/sales-by-genre")
    public ResponseEntity<Page<SalesByGenreDTO>> getSalesByGenreReport(
            @PageableDefault(size = 20) Pageable pageable) {

        if (pageable.getPageSize() > 100) {
            pageable = PageRequest.of(pageable.getPageNumber(), 100, pageable.getSort());
        }

        return ResponseEntity.ok(reportService.getSalesByGenreReport(pageable));
    }
}
