package com.example.resumesearch;

public class Resume {
    private String name;
    private String skills;

    public Resume(String name, String skills) {
        this.name = name;
        this.skills = skills;
    }

    public String getName() {
        return name;
    }

    public String getSkills() {
        return skills;
    }
}