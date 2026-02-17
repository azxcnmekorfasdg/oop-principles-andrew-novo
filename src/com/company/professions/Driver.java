package com.company.professions;


public class Driver extends Person {
    private double drivingExp;

    public Driver(String fullName, double drivingExp){
        super (fullName);
        this.drivingExp = drivingExp;
    }

    public double getDrivingExp(){
        return this.drivingExp;
    }
    public void setDrivingExp(double drivingExp){
        this.drivingExp = drivingExp;
    }

    @Override
    public String toString() {
        return "Водитель: " + getFullName() + ", Опыт вождения:" + this.drivingExp + " ";
    }




}
