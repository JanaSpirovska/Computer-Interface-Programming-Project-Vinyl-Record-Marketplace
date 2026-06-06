package com.example.VinylRecordMarketplace.dto;

public class SalesByGenreDTO {

    private String genre;
    private Long totalSales;
    private Double totalRevenue;

    public SalesByGenreDTO(Object genre, Object totalSales, Object totalRevenue) {
        this.genre = (genre != null) ? genre.toString() : null;

        this.totalSales = (totalSales instanceof Number) ? ((Number) totalSales).longValue() : 0L;

        this.totalRevenue = (totalRevenue instanceof Number) ? ((Number) totalRevenue).doubleValue() : 0.0;
    }

    public String getGenre() {
        return genre;
    }

    public Long getTotalSales() {
        return totalSales;
    }

    public Double getTotalRevenue() {
        return totalRevenue;
    }
}