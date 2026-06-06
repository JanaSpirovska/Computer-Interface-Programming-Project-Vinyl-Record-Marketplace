package com.example.VinylRecordMarketplace.service;

import com.example.VinylRecordMarketplace.entity.Listing;
import com.example.VinylRecordMarketplace.enums.ListingStatus;
import com.example.VinylRecordMarketplace.exception.ConflictException;
import com.example.VinylRecordMarketplace.exception.ResourceNotFoundException;
import com.example.VinylRecordMarketplace.repository.ListingRepository;
import com.example.VinylRecordMarketplace.repository.OrderRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ListingService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ListingRepository listingRepository;

    public Page<Listing> getAllListings(Pageable pageable) {
        return listingRepository.findByStatusNot(ListingStatus.DELETED, pageable);
    }

    public Listing getListingById(Long id) {
        return listingRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Listing not found"));
    }

    public Listing createListing(Listing listing) {
        return listingRepository.save(listing);
    }

    public Listing updateListing(Long id, Listing updatedListing) {

        Listing listing = listingRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Listing not found"));

        if (listing.getStatus() != ListingStatus.AVAILABLE) {
            throw new ConflictException("Cannot edit listing unless it is AVAILABLE");
        }

        listing.setArtist(updatedListing.getArtist());
        listing.setAlbumTitle(updatedListing.getAlbumTitle());
        listing.setYear(updatedListing.getYear());
        listing.setGenre(updatedListing.getGenre());
        listing.setCondition(updatedListing.getCondition());
        listing.setPriceEur(updatedListing.getPriceEur());
        listing.setSellerId(updatedListing.getSellerId());

        return listingRepository.save(listing);
    }

    @Transactional
    public Listing markAsSold(Long id) {

        Listing listing = listingRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Listing not found"));

        listing.setStatus(ListingStatus.SOLD);

        return listingRepository.save(listing);
    }

    @Transactional
    public void deleteListing(Long id) {

        Listing listing = listingRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Listing not found"));

        if (listing.getStatus() == ListingStatus.SOLD) {
            throw new ConflictException("Cannot delete a sold listing");
        }

        listing.setStatus(ListingStatus.DELETED);
        listingRepository.save(listing);
    }
}