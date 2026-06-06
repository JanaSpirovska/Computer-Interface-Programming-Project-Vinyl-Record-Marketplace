package com.example.VinylRecordMarketplace.controller;

import com.example.VinylRecordMarketplace.entity.Listing;
import com.example.VinylRecordMarketplace.entity.Order;
import com.example.VinylRecordMarketplace.service.ListingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/listings")
public class ListingController {

    @Autowired
    private ListingService listingService;

    @GetMapping("/listings")
    public ResponseEntity<Page<Listing>> getAllListings(
            @PageableDefault(size = 20) Pageable pageable) {

        if (pageable.getPageSize() > 100) {
            pageable = Pageable.ofSize(100)
                    .withPage(pageable.getPageNumber());
        }

        return ResponseEntity.ok(listingService.getAllListings(pageable));
    }

    @PostMapping("/listings")
    public ResponseEntity<Listing> createListing(@RequestBody Listing listing) {
        return ResponseEntity.ok(listingService.createListing(listing));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Listing> getListingById(@PathVariable Long id) {
        return ResponseEntity.ok(listingService.getListingById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Listing> editListing(@PathVariable Long id, @RequestBody Listing updatedListing) {

        Listing editedVersion = listingService.updateListing(id, updatedListing);

        return ResponseEntity.ok(editedVersion);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteListing(@PathVariable Long id) {

        listingService.deleteListing(id);

        return ResponseEntity.noContent().build();
    }
}