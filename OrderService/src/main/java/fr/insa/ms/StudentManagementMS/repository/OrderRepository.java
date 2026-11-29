package fr.insa.ms.StudentManagementMS.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import fr.insa.ms.StudentManagementMS.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
