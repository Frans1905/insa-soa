package fr.insa.ms.StudentManagementMS.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import fr.insa.ms.StudentManagementMS.client.RestClient;
import fr.insa.ms.StudentManagementMS.enums.FoodType;
import fr.insa.ms.StudentManagementMS.model.FoodItem;
import fr.insa.ms.StudentManagementMS.model.Order;
import fr.insa.ms.StudentManagementMS.model.OrderIngredient;
import fr.insa.ms.StudentManagementMS.repository.OrderRepository;

class OrderServiceTests {
    private final OrderRepository repository = mock(OrderRepository.class);
    private final RestClient client = mock(RestClient.class);
    private final OrderService service = new OrderService(repository, client);

    @Test
    void checksCustomerBeforeCreatingOrUpdatingOrder() {
        Order order = new Order();
        order.setCustomerId(3);
        when(repository.findById(1L)).thenReturn(Optional.of(order));
        assertThrows(ResponseStatusException.class, () -> service.createOrder(order));
        assertThrows(ResponseStatusException.class, () -> service.updateOrderCustomerId(1L, 4));
        verify(repository, never()).save(any());
        assertEquals(3, order.getCustomerId());
        when(client.customerExists(4)).thenReturn(true);
        service.updateOrderCustomerId(1L, 4);
        assertEquals(4, order.getCustomerId());
    }

    @Test
    void comparesTotalIngredientsAgainstCurrentStock() {
        Order order = new Order();
        OrderIngredient first = new OrderIngredient();
        first.setFoodType(FoodType.HAM);
        first.setCount(3);
        OrderIngredient second = new OrderIngredient();
        second.setFoodType(FoodType.HAM);
        second.setCount(2);
        order.setIngredients(List.of(first, second));
        FoodItem item = new FoodItem();
        item.setType(FoodType.HAM);
        item.setCount(4);
        when(repository.findById(1L)).thenReturn(Optional.of(order));
        when(repository.findAll()).thenReturn(List.of(order));
        when(client.getStock()).thenReturn(List.of(item));
        assertTrue(service.needsReplenishment(1L));
        assertEquals(List.of(order), service.getOrdersAwaitingReplenishment());
        item.setCount(5);
        assertFalse(service.needsReplenishment(1L));
        when(client.getStock()).thenReturn(List.of());
        assertTrue(service.needsReplenishment(1L));
    }
}
