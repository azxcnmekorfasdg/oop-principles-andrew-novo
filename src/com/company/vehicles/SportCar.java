package com.company.vehicles;

import com.company.details.Engine;
import com.company.professions.Driver;

public class SportCar extends Car{
    private double maxSpeed;

    public SportCar(double maxSpeed, String markAuto, String classAuto, double weight, Driver driver, Engine engine){
        super(markAuto, classAuto, weight, driver, engine);
        this.maxSpeed = maxSpeed;
    }
    public double getMaxSpeed(){
        return this.maxSpeed;
    }
    public void setMaxSpeed(double maxSpeed){
        this.maxSpeed= maxSpeed;
    }

    @Override
    public String toString(){
        return "Спорткар: { " + "Марка авто:"+ getMarkAuto() + ", " + " Класс автомобиля:" + getClassAuto() + ", " +
                " Вес автомобиля:" + getWeight() + ", " +  " Водитель:" + getDriver() + ", " +  "Мотор:" + getEngine() + ", " +
                "Максимальная скорость:" + this.maxSpeed +" }";
    }
}
