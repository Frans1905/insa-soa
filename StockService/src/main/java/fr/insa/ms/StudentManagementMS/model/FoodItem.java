package fr.insa.ms.StudentManagementMS.model;

import fr.insa.ms.StudentManagementMS.enums.FoodType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "food_item")
public class FoodItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "itemId")
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(name = "food_type")
    private FoodType food_type;
    
    @Column(name = "count")
    private int count;
    
    public FoodItem() {
    	
    }
    
    public FoodItem(FoodType t, int count) {
    	this.food_type = t;
    	this.count = count;
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public FoodType getType() {
		return food_type;
	}

	public void setType(FoodType type) {
		this.food_type = type;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}
		
}
