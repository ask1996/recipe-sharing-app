package com.ask.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
public class Recipe {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    private String title;

    @ManyToOne
    private User user;
    private String image;
    private String description;
    private boolean vegetarian;
    private LocalDate createdDate;

    private List<Long> likes = new ArrayList<>();

}
