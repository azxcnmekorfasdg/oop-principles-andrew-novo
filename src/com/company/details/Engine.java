package com.company.details;

public class Engine {
    private double powerEngine;
    private String creatorEngine;

    public Engine (double power, String creator){
        this.powerEngine = power;
        this.creatorEngine = creator;
    }
    public double getPowerEngine(){
        return this.powerEngine;
    }
    public String getCreatorEngine(){
        return this.creatorEngine;
    }
    public void setPowerEngine(double powerEngine){
        this.powerEngine = powerEngine;
    }
    public void setCreatorEngine(String creatorEngine){
        this.creatorEngine = creatorEngine;
    }
    public String toString() {
        return "Мощность двигателя: " + getPowerEngine() + ", Производитель двигателя: " + this.creatorEngine + " ";
    }






}
