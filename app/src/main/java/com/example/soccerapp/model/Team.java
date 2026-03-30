package com.example.soccerapp.model;



public class Team implements SoccerEntity {

    private String id;
    private String name;
    private String country;
    private String league;

    public Team(String id, String name, String country, String league) {
        this.id = id;
        this.name = name;
        this.country = country;
        this.league = league;
    }

    public String getLeague() {
        return league;
    }

    public String getCountry() {
        return country;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getName() {
        return name;
    }
}