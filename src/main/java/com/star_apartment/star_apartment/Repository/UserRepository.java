package com.star_apartment.star_apartment.Repository;


import com.star_apartment.star_apartment.Entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository
        extends MongoRepository<User, String> {

    Optional<User> findByFlatNumber(String flatNumber);

    Optional<User> findByUserName(String userName);

    Optional<User> findByUserNameIgnoreCase(String userName);

    boolean existsByFlatNumber(String flatNumber);
}