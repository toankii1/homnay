package com.iuh.food_service.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "foods")
@Data // Lombok tự sinh Getter/Setter
@NoArgsConstructor
@AllArgsConstructor

public class Food {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private Double price;
    private String imageUrl;
    private Boolean isAvailable = true;
}
