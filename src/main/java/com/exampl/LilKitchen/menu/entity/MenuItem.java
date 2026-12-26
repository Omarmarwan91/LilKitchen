package com.exampl.LilKitchen.menu.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class MenuItem {
    @Id
    private Long id;
    private String name;
    private String description;
    private Double price;
    private Boolean available;

}
