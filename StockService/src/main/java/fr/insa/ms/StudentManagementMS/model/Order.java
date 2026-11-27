package fr.insa.ms.StudentManagementMS.model;

import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "customer_order")
public class Order {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "orderId")
    private int id;

    @Column(name = "name")
    private String name;
    
    @Column(name = "cost")
    private float cost;
    
    @ManyToOne
    @JoinColumn(name="customerId")
    private Customer customer;
    
    @ElementCollection
    @CollectionTable(
        name = "order_ingredients",
        joinColumns = @JoinColumn(name = "orderId")
    )
    private List<OrderIngredient> ingredients;
    
    public Order() {
    	
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public float getCost() {
		return cost;
	}

	public void setCost(float cost) {
		this.cost = cost;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public List<OrderIngredient> getIngredients() {
		return ingredients;
	}

	public void setIngredients(List<OrderIngredient> ingredients) {
		this.ingredients = ingredients;
	}
	
	
    
    
}
