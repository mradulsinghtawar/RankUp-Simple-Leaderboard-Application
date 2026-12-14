package com.rankup;

import jakarta.persistence.*;

@Entity
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int points;

    public Player() {}

    public Player(String name, int points) {
        this.name = name;
        this.points = points;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public int getPoints() { return points; }
    public void setName(String name) { this.name = name; }
    public void setPoints(int points) { this.points = points; }
}
