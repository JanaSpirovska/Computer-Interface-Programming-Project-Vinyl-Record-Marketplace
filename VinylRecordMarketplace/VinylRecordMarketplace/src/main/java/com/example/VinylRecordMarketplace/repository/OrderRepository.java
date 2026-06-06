package com.example.VinylRecordMarketplace.repository;

import com.example.VinylRecordMarketplace.dto.SalesByGenreDTO;
import com.example.VinylRecordMarketplace.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("""
        SELECT l.genre AS genre, 
               COUNT(o) AS totalSales, 
               SUM(l.priceEur) AS totalRevenue 
        FROM Order o 
        JOIN o.listing l 
        WHERE l.status = com.example.VinylRecordMarketplace.enums.ListingStatus.SOLD 
        GROUP BY l.genre
    """)
    List<SalesByGenreDTO> getSalesByGenre();

    Page<Order> findByBuyerIdAndDeletedAtIsNull(Long buyerId, Pageable pageable);

    Page<Order> findByDeletedAtIsNull(Pageable pageable);

    @Query(
            value = """
            SELECT l.genre AS genre,
                   COUNT(o.id) AS totalSales,
                   SUM(l.priceEur) AS totalRevenue
            FROM Order o
            JOIN o.listing l
            GROUP BY l.genre
        """,
            countQuery = "SELECT COUNT(DISTINCT l.genre) FROM Order o JOIN o.listing l"
    )
    Page<SalesByGenreDTO> getSalesByGenreReport(Pageable pageable);
}