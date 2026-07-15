package com.usercrud.usercrudexercise.models;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    // ID DEL USUARIO
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Atributos del usuario
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String lastName;
    // correo
    @Column(nullable = false, unique = true, length = 150)
    private String email;  
    // edad
    @Column(nullable = false)
    private int age;



    // getters and setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }


    

    

    
    
}
