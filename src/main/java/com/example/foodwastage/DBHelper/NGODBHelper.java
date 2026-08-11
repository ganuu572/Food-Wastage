package com.example.foodwastage.DBHelper;


import com.example.foodwastage.model.NGO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class NGODBHelper {

    @Autowired
    private MongoTemplate mongoTemplate;

    // Get All NGOs
    public List<NGO> getAll() {
        return mongoTemplate.findAll(NGO.class);
    }

    // Get NGO By ID
    public NGO getById(String id) {
        return mongoTemplate.findById(id, NGO.class);
    }

    // Add NGO
    public NGO add(NGO ngo) {
        return mongoTemplate.save(ngo);
    }

    // Update NGO
    public NGO update(String id, NGO ngo) {
        ngo.setNGOId(id);
        return mongoTemplate.save(ngo);
    }

    // Delete NGO
    public boolean delete(String id) {

        NGO ngo = mongoTemplate.findById(id, NGO.class);

        if (ngo != null) {
            mongoTemplate.remove(ngo);
            return true;
        }

        return false;
    }

    // Login using Email and Password
    public NGO login(String email, String password) {

        Query query = new Query();

        query.addCriteria(
                Criteria.where("email").is(email)
                        .and("password").is(password)
        );

        return mongoTemplate.findOne(query, NGO.class);
    }
}
