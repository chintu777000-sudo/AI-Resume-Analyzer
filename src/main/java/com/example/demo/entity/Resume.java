package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Resume {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private int atsScore;

    private String skills;

    private String suggestions;

    public Resume() {
    }

    public Resume(String name, int atsScore, String skills, String suggestions) {
        this.name = name;
        this.atsScore = atsScore;
        this.skills = skills;
        this.suggestions = suggestions;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAtsScore() {
        return atsScore;
    }

    public String getSkills() {
        return skills;
    }

    public String getSuggestions() {
        return suggestions;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAtsScore(int atsScore) {
        this.atsScore = atsScore;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public void setSuggestions(String suggestions) {
        this.suggestions = suggestions;
    }
}