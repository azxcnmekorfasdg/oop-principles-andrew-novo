package com.company.vehicles;

import com.company.details.Engine;
import com.company.professions.Driver;

public class Lorry extends Car{
    private double maxCargo;

    public Lorry(double maxCargo, String markAuto, String classAuto, double weight, Driver driver, Engine engine){
        super(markAuto, classAuto, weight, driver, engine);
        this.maxCargo = maxCargo;
    }
    public void setMaxCargo(double maxCargo){
        this.maxCargo = maxCargo;
    }
    public double getMaxCargo(){
        return this.maxCargo;
    }
    @Override
    public String toString(){
        return "Грузовик: { " + "Марка авто:"+ getMarkAuto() + ", " +  " Класс автомобиля:" + getClassAuto() + ", " +
                " Вес автомобиля:" + getWeight() + ", " +  " Водитель:" + getDriver() + ", " +  "Мотор:" + getEngine() + ", " +
                "Грузоподьемность:" + this.maxCargo +" }";
    }

}
