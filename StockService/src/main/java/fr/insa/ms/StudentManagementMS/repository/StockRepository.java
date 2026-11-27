package fr.insa.ms.StudentManagementMS.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import fr.insa.ms.StudentManagementMS.enums.FoodType;
import fr.insa.ms.StudentManagementMS.model.FoodItem;
import jakarta.transaction.Transactional;

public interface StockRepository extends JpaRepository<FoodItem, Long> {

	@Query("SELECT f FROM FoodItem f WHERE f.food_type = ?1")
	FoodItem findByFoodType(FoodType foodType);
	
	@Modifying
    @Transactional
	@Query("update FoodItem f set f.count = ?1 where f.id = ?2")
	void setItemCountById(int count, Long orderId);
	
	@Modifying
    @Transactional
	@Query("update FoodItem f set f.food_type = ?1 where f.id = ?2")
	void setItemTypeById(FoodType type, Long orderId);
	
}
