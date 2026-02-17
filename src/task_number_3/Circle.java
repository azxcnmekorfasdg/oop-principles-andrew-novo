package task_number_3;


public class Circle extends Shape {
    private double x;
    private double y;
    private double radius;

    public Circle(String color, double x, double y, double radius) {
        super(color);
        this.x = x;
        this.y = y;
        this.radius = radius;
    }
    @Override
    public void draw(){
        System.out.println("Рисуем круг: цвета " + this.color + " c центром " + this.x + " " + this.y + " и радиусом " + this.radius);

    }
}
