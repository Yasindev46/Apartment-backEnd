package com.star_apartment.star_apartment;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Component;

@Component
public class MongoConnectionCheck {

    @Autowired
    private MongoTemplate mongoTemplate;

    @PostConstruct
    public void checkConnection() {

        System.out.println(
                "MongoDB Database: " +
                        mongoTemplate.getDb().getName()
        );

        System.out.println(
                "MongoDB Host: " +
                        mongoTemplate.getDb().getClass()
//                                .getMongoClient()
//                                .getClusterDescription()
        );
    }
}