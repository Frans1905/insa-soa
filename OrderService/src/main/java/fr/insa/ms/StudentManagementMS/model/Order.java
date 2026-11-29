package fr.insa.ms.StudentManagementMS.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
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
    
    @Column(name="customerId")
    private int customerId;
    
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
        name = "order_ingredients",
        joinColumns = @JoinColumn(name = "orderId")
    )
    private List<OrderIngredient> ingredients = new ArrayList<>();
    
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

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public List<OrderIngredient> getIngredients() {
		return ingredients;
	}

	public void setIngredients(List<OrderIngredient> ingredients) {
		this.ingredients = ingredients;
	}
	
	
    
    
}
