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

import fr.insa.ms.StudentManagementMS.model.Order;
import fr.insa.ms.StudentManagementMS.model.OrderIngredient;
import fr.insa.ms.StudentManagementMS.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody Order order) {
        return ResponseEntity.ok(orderService.createOrder(order));
    }

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    @PutMapping("/{id}/name")
    public ResponseEntity<Void> updateOrderName(@PathVariable Long id, @RequestBody String name) {
        orderService.updateOrderName(id, name);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/cost")
    public ResponseEntity<Void> updateOrderCost(@PathVariable Long id, @RequestBody float cost) {
        orderService.updateOrderCost(id, cost);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/ingredients")
    public ResponseEntity<Void> updateOrderIngredients(@PathVariable Long id, @RequestBody List<OrderIngredient> ingredients) {
        orderService.updateOrderIngredients(id, ingredients);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/customerId")
    public ResponseEntity<Void> updateOrderCustomerId(@PathVariable Long id, @RequestBody int customerId) {
        orderService.updateOrderCustomerId(id, customerId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/awaiting-replenishment")
    public ResponseEntity<Boolean> needsReplenishment(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.needsReplenishment(id));
    }

    @GetMapping("/awaiting-replenishment")
    public ResponseEntity<List<Order>> getOrdersAwaitingReplenishment() {
        return ResponseEntity.ok(orderService.getOrdersAwaitingReplenishment());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }
}
