package com.company.vehicles;
import com.company.details.Engine;
import com.company.professions.Driver;

import java.util.EmptyStackException;

public class Car {
    private String markAuto;
    private String classAuto;
    private double weight;
    private Driver driver;
    private Engine engine;

    public Car(String markAuto, String classAuto, double weight, Driver driver, Engine engine){
        this.markAuto = markAuto;
        this.classAuto = classAuto;
        this.weight = weight;
        this.driver = driver;
        this.engine = engine;
    }
    public String getMarkAuto(){
        return this.markAuto;
    }
    public String getClassAuto(){
        return this.classAuto;
    }
    public double getWeight(){
        return this.weight;
    }
    public Driver getDriver(){
        return this.driver;
    }
    public Engine getEngine(){
        return this.engine;
    }
    public void setMarkAuto(String markAuto){
        this.markAuto = markAuto;
    }
    public void setClassAuto(String classAuto){
        this.classAuto = classAuto;
    }
    public void setWeight(double weight){
        this.weight = weight;
    }
    public void setDriver(Driver driver){
        this.driver = driver;
    }
    public void setEngine(Engine engine){
        this.engine = engine;
    }

    public void start(){
        System.out.println("Поехали");
    }
    public void stop(){
        System.out.println("Останавливаемся");
    }
    public void turnRight(){
        System.out.println("Поворот направо");
    }
    public void turnLeft(){
        System.out.println("Поворот налеов");
    }


    public String toString(){
        return "Автомобиль: { " + "Марка авто:"+ this.markAuto  + ", " + "Класс автомобиля:" + this.classAuto
                + ", " + "Вес автомобиля:" + this.weight + ", " + this.driver + ", " + this.engine + " }";
    }






}
