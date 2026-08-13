package com.jing.rv;

public class Country {
    private String name;
    private String capital;
    private  String population;

    public Country(String capital, String name, String population) {
        this.capital = capital;
        this.name = name;
        this.population = population;
    }

    public String getCapital() {
        return capital;
    }

    public void setCapital(String capital) {
        this.capital = capital;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPopulation() {
        return population;
    }

    public void setPopulation(String population) {
        this.population = population;
    }
}
