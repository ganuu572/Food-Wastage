package com.example.foodwastage.DBHelper;


import com.example.foodwastage.model.Review;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ReviewDBHelper {

    @Autowired
    private MongoTemplate mongoTemplate;

    // Get All Reviews
    public List<Review> getAll() {
        return mongoTemplate.findAll(Review.class);
    }

    // Get Review By ID
    public Review getById(String id) {
        return mongoTemplate.findById(id, Review.class);
    }

    // Add Review
    public Review add(Review review) {
        return mongoTemplate.save(review);
    }

    // Update Review
    public Review update(String id, Review review) {
        review.setReviewId(id);
        return mongoTemplate.save(review);
    }

    // Delete Review
    public boolean delete(String id) {

        Review review = mongoTemplate.findById(id, Review.class);

        if (review != null) {
            mongoTemplate.remove(review);
            return true;
        }

        return false;
    }
}