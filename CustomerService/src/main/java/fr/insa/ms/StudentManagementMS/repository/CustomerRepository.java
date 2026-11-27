package fr.insa.ms.StudentManagementMS.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import fr.insa.ms.StudentManagementMS.model.Customer;
import jakarta.transaction.Transactional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

	@Modifying
	@Transactional
	@Query("update Customer u set u.surname = ?1 where u.id = ?2")
	void setCustomerSurnameById(String surname, Long userId);
	
	@Modifying
	@Transactional
	@Query("update Customer u set u.name = ?1 where u.id = ?2")
	void setCustomerNameById(String name, Long userId);
	
}
