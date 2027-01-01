package com.star_apartment.star_apartment.Entity;


import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class User {

    @Id
    private String id;

    @Indexed(unique = true)
    private String flatNumber;

//    @NonNull
    private String owner;

    private String phone;

//    @NonNull
    private String userName;

    private String password;



//    public User(String g01, String dadapirShaikh, String s, String dadapir) {
//    }

//    public User() {
//    }
//
    public User(String flatNumber, String owner,
                String phone, String userName,String password) {
        this.flatNumber = flatNumber;
        this.owner = owner;
        this.phone = phone;
        this.userName = userName;
        this.password = password;
    }
//
//    public String getId() {
//        return id;
//    }
//
//    public void setId(String id) {
//        this.id = id;
//    }
//
//    public String getFlatNumber() {
//        return flatNumber;
//    }
//
//    public void setFlatNumber(String flatNumber) {
//        this.flatNumber = flatNumber;
//    }
//
//    public String getOwner() {
//        return owner;
//    }
//
//    public void setOwner(String owner) {
//        this.owner = owner;
//    }
//
//    public String getPhone() {
//        return phone;
//    }
//
//    public void setPhone(String phone) {
//        this.phone = phone;
//    }
//
//    public String getUserName() {
//        return userName;
//    }
//
//    public void setUserName(String userName) {
//        this.userName = userName;
//    }
}