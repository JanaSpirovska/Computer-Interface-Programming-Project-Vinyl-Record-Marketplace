package com.example.VinylRecordMarketplace.entity;

import com.example.VinylRecordMarketplace.enums.Genre;
import com.example.VinylRecordMarketplace.enums.ListingStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import com.example.VinylRecordMarketplace.enums.Condition;
import jakarta.validation.constraints.NotNull;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Listing {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "The artist must not be blank!")
    private String artist;
    @NotBlank(message = "The album title must not be blank!")
    private String albumTitle;

    @Min(1940)
    @Max(2026)
    @Column(name = "`year`")
    private int year;

    @NotNull(message = "The genre must not be null!")
    @Enumerated(EnumType.STRING)
    private Genre genre;

    @NotNull(message = "The condition must not be null!")
    @Enumerated(EnumType.STRING)
    private Condition condition;

    @Min(1)
    private int priceEur;

    @NotNull(message = "The seller ID must not be null")
    private Long sellerId;

    @Enumerated(EnumType.STRING)
    private ListingStatus status = ListingStatus.AVAILABLE;

    @JsonIgnore
    @OneToOne(mappedBy = "listing")
        private Order order;

    public Listing() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getAlbumTitle() {
        return albumTitle;
    }

    public void setAlbumTitle(String albumTitle) {
        this.albumTitle = albumTitle;
    }

    public ListingStatus getStatus() {
        return status;
    }

    public void setStatus(ListingStatus status) {
        this.status = status;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public Condition getCondition() {
        return condition;
    }

    public void setCondition(Condition condition) {
        this.condition = condition;
    }

    public int getPriceEur() {
        return priceEur;
    }

    public void setPriceEur(int priceEur) {
        this.priceEur = priceEur;
    }

    public Long getSellerId() {
        return sellerId;
    }

    public void setSellerId(Long sellerId) {
        this.sellerId = sellerId;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}
