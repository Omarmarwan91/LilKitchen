package com.exampl.LilKitchen.menu.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Category {
    @Id
    private Long Id;

    private String name;
    private String description;

}
