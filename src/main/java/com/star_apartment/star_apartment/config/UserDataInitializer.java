package com.star_apartment.star_apartment.config;

import com.star_apartment.star_apartment.Entity.User;
import com.star_apartment.star_apartment.Repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class UserDataInitializer {

    @Bean
    CommandLineRunner initializeUsers(UserRepository userRepository) {

        return args -> {

            List<User> users = List.of(
                    new User("G01", "Dadapir Shaikh","", "Dadapir","new@123"),

                    new User("101", "Wasim Qureshi","", "Wasim","new@123"),

                    new User("102", "Nargis Bano", "", "Nargis","new@123"),

                    new User("201", "Mohasin Shaikh", "", "Mohasin","new@123"),

                    new User("202", "Yasin Mulla", "", "Yasin","new@123"),

                    new User("301", "Anantha Dhor", "", "Anantha","new@123"),

                    new User("302", "Imran Mulla", "", "Imran","new@123")
            );

            for (User user : users) {

                if (!userRepository.existsByFlatNumber(
                        user.getFlatNumber())) {

                    userRepository.save(user);
                }
            }

            System.out.println(
                    "Star Apartment users initialized successfully!"
            );
        };
    }
}