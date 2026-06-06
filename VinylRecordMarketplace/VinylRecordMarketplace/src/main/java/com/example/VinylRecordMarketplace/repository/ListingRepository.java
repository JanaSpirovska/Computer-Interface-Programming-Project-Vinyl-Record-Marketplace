package com.example.VinylRecordMarketplace.repository;

import com.example.VinylRecordMarketplace.entity.Listing;
import com.example.VinylRecordMarketplace.enums.ListingStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ListingRepository extends JpaRepository<Listing, Long> {
    Page<Listing> findByStatusNot(ListingStatus status, Pageable pageable);
}
