package fr.insa.ms.StudentManagementMS.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import fr.insa.ms.StudentManagementMS.enums.FoodType;
import fr.insa.ms.StudentManagementMS.model.Customer;
import fr.insa.ms.StudentManagementMS.model.FoodItem;
import fr.insa.ms.StudentManagementMS.model.Order;
import fr.insa.ms.StudentManagementMS.model.OrderIngredient;
import fr.insa.ms.StudentManagementMS.repository.StockRepository;

@Service
public class StockService {
	
	private final StockRepository stockRepository;
	
	public StockService(StockRepository s) {
		this.stockRepository = s;
	}
	
	public FoodItem createItem(FoodItem item) {
		  return stockRepository.save(item);
	}
	
	public void deleteItem(Long itemId) {
		  stockRepository.deleteById(itemId);
	}
	
	public void updateItemCount(Long itemId, int count) {
		stockRepository.setItemCountById(count, itemId);
	}
	
	public void updateItemType(Long itemId, FoodType type) {
		stockRepository.setItemTypeById(type, itemId);
	}
	
	public boolean needsReplenishment(Order order) {

	    for (OrderIngredient ingredient : order.getIngredients()) {

	        FoodItem stock = stockRepository
	            .findByFoodType(ingredient.getFoodType());

	        if (stock == null || stock.getCount() < ingredient.getCount()) {
	            return true;
	        }
	    }

	    return false;
	}
	
    public FoodItem replenishStock(FoodType foodType, int amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Replenishment amount must be positive"
            );
        }

        FoodItem item = stockRepository.findByFoodType(foodType);

        if (item == null) {
            throw new RuntimeException("Food item not found");
        }

        item.setCount(item.getCount() + amount);

        return stockRepository.save(item);
    }

	public FoodItem findByFoodType(FoodType foodType) {
		// TODO Auto-generated method stub
		return stockRepository.findByFoodType(foodType);
	}

	public List<FoodItem> findAll() {
		// TODO Auto-generated method stub
		return stockRepository.findAll();
	}

	public FoodItem findById(Long itemId) {
		// TODO Auto-generated method stub
		return stockRepository.getById(itemId);
	}
}
