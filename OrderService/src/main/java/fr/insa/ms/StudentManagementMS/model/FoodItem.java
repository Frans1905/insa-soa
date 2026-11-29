package fr.insa.ms.StudentManagementMS.model;

import fr.insa.ms.StudentManagementMS.enums.FoodType;

public class FoodItem {

    private FoodType type;
    private int count;

    public FoodType getType() {
        return type;
    }

    public void setType(FoodType type) {
        this.type = type;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}
