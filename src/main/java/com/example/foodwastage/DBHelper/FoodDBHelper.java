package com.example.foodwastage.DBHelper;

import com.example.foodwastage.model.Food;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class FoodDBHelper {

    @Autowired
    private MongoTemplate mongoTemplate;

    // Get All Food
    public List<Food> getAll() {
        return mongoTemplate.findAll(Food.class);
    }

    // Get Food By ID
    public Food getById(String id) {
        return mongoTemplate.findById(id, Food.class);
    }

    // Add Food
    public Food add(Food food) {
        return mongoTemplate.save(food);
    }

    // Update Food
    public Food update(String id, Food food) {
        food.setFoodId(id);
        return mongoTemplate.save(food);
    }

    // Delete Food
    public boolean delete(String id) {

        Food food = mongoTemplate.findById(id, Food.class);

        if (food != null) {
            mongoTemplate.remove(food);
            return true;
        }

        return false;
    }
}
