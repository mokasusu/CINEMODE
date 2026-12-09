package com.cinemode.mobile.responsitory;

import com.cinemode.mobile.entity.Film;
import com.cinemode.mobile.entity.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoodItemRepository extends JpaRepository<FoodItem, String> {
}
