package com.foodcourt.repository;

import com.foodcourt.entity.FoodItem;
import java.util.List;
import org.springframework.data.jpa.repository.*;

public interface FoodItemRepository extends JpaRepository<FoodItem, Long> {
    // join fetch loads each item's restaurant in the same query
    @Query("select f from FoodItem f join fetch f.restaurant r order by r.id, f.name")
    List<FoodItem> findMenu();
}
