package com.cinemode.mobile.responsitory;

import com.cinemode.mobile.entity.Film;
import com.cinemode.mobile.entity.FoodInvoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoodInvoiceRepository extends JpaRepository<FoodInvoice, Long> {
}
