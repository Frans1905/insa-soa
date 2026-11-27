package fr.insa.ms.StudentManagementMS.controller;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.insa.ms.StudentManagementMS.enums.FoodType;
import fr.insa.ms.StudentManagementMS.model.FoodItem;
import fr.insa.ms.StudentManagementMS.service.StockService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/stock")
public class StockController {

    private final StockService stockService;
    
    public StockController(StockService s) {
    	this.stockService = s;
    }
    
    @PostMapping
    public ResponseEntity<FoodItem> createItem(
            @RequestBody FoodItem item) {

        return ResponseEntity.ok(
            stockService.createItem(item)
        );
    }
    
    @GetMapping("/{itemId}")
    public ResponseEntity<FoodItem> getStockById(
            @PathVariable Long itemId) {

        return ResponseEntity.ok(
            stockService.findById(itemId)
        );
    }
    
    @GetMapping("/type/{foodType}")
    public ResponseEntity<FoodItem> getStockByFoodType(
            @PathVariable FoodType foodType) {

        return ResponseEntity.ok(
            stockService.findByFoodType(foodType)
        );
    }

    @GetMapping
    public ResponseEntity<List<FoodItem>> getAllStock() {
        return ResponseEntity.ok(
            stockService.findAll()
        );
    }
    
    @PutMapping("/{itemId}/count")
    public ResponseEntity<Void> updateItemCount(
            @PathVariable Long itemId,
            @RequestBody Integer count) {

        stockService.updateItemCount(itemId, count);

        return ResponseEntity.noContent().build();
    }
    
    @PutMapping("/{itemId}/type")
    public ResponseEntity<Void> updateItemType(
            @PathVariable Long itemId,
            @RequestBody FoodType type) {

        stockService.updateItemType(itemId, type);

        return ResponseEntity.noContent().build();
    }
    
    @PutMapping("/{foodType}/replenish")
    public ResponseEntity<FoodItem> replenishStock(
            @PathVariable FoodType foodType,
            @RequestBody Integer amount) {

        return ResponseEntity.ok(
            stockService.replenishStock(foodType, amount)
        );
    }
    
    @DeleteMapping("/{itemId}")
    public ResponseEntity<Void> deleteItem(
            @PathVariable Long itemId) {

        stockService.deleteItem(itemId);

        return ResponseEntity.noContent().build();
    }

}