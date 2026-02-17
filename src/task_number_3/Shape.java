package task_number_3;

public abstract class Shape {

    protected String color;

    public Shape(String color){
        this.color = color;
    }

    public String getColor(){
        return color;
    }

    public abstract void draw();
}
