package fr.insa.ms.StudentManagementMS.service;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import fr.insa.ms.StudentManagementMS.client.RestClient;
import fr.insa.ms.StudentManagementMS.enums.FoodType;
import fr.insa.ms.StudentManagementMS.model.FoodItem;
import fr.insa.ms.StudentManagementMS.model.Order;
import fr.insa.ms.StudentManagementMS.model.OrderIngredient;
import fr.insa.ms.StudentManagementMS.repository.OrderRepository;
import jakarta.transaction.Transactional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final RestClient restClient;

    public OrderService(OrderRepository orderRepository, RestClient restClient) {
        this.orderRepository = orderRepository;
        this.restClient = restClient;
    }

    public Order createOrder(Order order) {
        checkCustomer(order.getCustomerId());
        return orderRepository.save(order);
    }

    @Transactional
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Transactional
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
    }

    @Transactional
    public void updateOrderName(Long id, String name) {
        getOrderById(id).setName(name);
    }

    @Transactional
    public void updateOrderCost(Long id, float cost) {
        getOrderById(id).setCost(cost);
    }

    @Transactional
    public void updateOrderIngredients(Long id, List<OrderIngredient> ingredients) {
        getOrderById(id).setIngredients(ingredients);
    }

    @Transactional
    public void updateOrderCustomerId(Long id, int customerId) {
        Order order = getOrderById(id);
        checkCustomer(customerId);
        order.setCustomerId(customerId);
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }

    @Transactional
    public boolean needsReplenishment(Long id) {
        return needsReplenishment(getOrderById(id), restClient.getStock());
    }

    @Transactional
    public List<Order> getOrdersAwaitingReplenishment() {
        List<FoodItem> stock = restClient.getStock();
        List<Order> orders = new ArrayList<>();
        for (Order order : orderRepository.findAll()) {
            if (needsReplenishment(order, stock)) {
                orders.add(order);
            }
        }
        return orders;
    }

    private boolean needsReplenishment(Order order, List<FoodItem> stock) {
        Map<FoodType, Long> required = new EnumMap<>(FoodType.class);
        for (OrderIngredient ingredient : order.getIngredients()) {
            required.merge(ingredient.getFoodType(), (long) ingredient.getCount(), Long::sum);
        }
        for (Map.Entry<FoodType, Long> entry : required.entrySet()) {
            FoodItem item = stock.stream().filter(s -> s.getType() == entry.getKey()).findFirst().orElse(null);
            if (item == null || item.getCount() < entry.getValue()) {
                return true;
            }
        }
        return false;
    }

    private void checkCustomer(int customerId) {
        if (!restClient.customerExists(customerId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Customer not found");
        }
    }
}
