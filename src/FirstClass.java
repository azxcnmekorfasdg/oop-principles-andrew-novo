import com.company.vehicles.Car;
import com.company.details.Engine;
import com.company.professions.Driver;
import com.company.vehicles.Lorry;
import com.company.vehicles.SportCar;
import task_number_2.Aspirant;
import task_number_2.Student;
import task_number_3.Shape;
import task_number_3.Circle;
import task_number_3.Rectangle;


public class FirstClass{
    public static void main(String[] args) {
        Driver firstDriver = new Driver("Петров В.В.", 2.5);
        Engine firstEngine = new Engine(3.5, "BMW");
        Driver secondDriver = new Driver("Сидоров С.С.", 20.5);
        Engine secondEngine = new Engine(4.5, "Audi");
        Driver thirdDriver = new Driver("Пушкин П.П.", 1.5);
        Engine thirdEngine = new Engine(5.2, "mercedec");


        Car firstCar = new Car("BMW", "Сидан", 1326.25, firstDriver, firstEngine);
        Car secondCar = new SportCar(280.4, "BMW", "Купе", 1253.26, secondDriver, secondEngine);
        Car thirdCar = new Lorry(4000.200, "mercedes", "Грузовик", 1253.26, thirdDriver, thirdEngine);
        System.out.println("Задание 1:");
        System.out.println(firstCar.toString() + "\n");
        System.out.println(secondCar.toString()+ "\n");
        System.out.println(thirdCar.toString()+ "\n");

        System.out.println("Задание 2:");
        Student[] sudentsArray = new Student[4];
        sudentsArray[0] = new Student("Петр", "Петров", "Т-14-1", 4.8);
        sudentsArray[1] = new Student("Иван", "Иванова", "СЭЗ-16-1", 5.0);
        sudentsArray[2] = new Aspirant("Алексей", "Сидоров", "МВС-17-2к", 4.9, "Машинное обучение");
        sudentsArray[3] = new Aspirant("Елена", "Смирнова", "МЭП-17-2", 5.0, "Нейросети");
        for(Student i : sudentsArray){
            System.out.println(i);
            int stipend = i.getScholarship();
            System.out.println("Стипендия: " + stipend + " руб. \n");
        }
        System.out.println("Задание 3:");
        Shape[] shapesArray = new Shape[4];
        shapesArray[0] = new Circle("красного", 2, 0, 5);
        shapesArray[1] = new Circle("зелёного", -3, 4, 3.5);
        shapesArray[2] = new Rectangle("синего", 1, 2, 4, 6);
        shapesArray[3] = new Rectangle("жёлтого", -2, -1, 6, 3);
        for (Shape i : shapesArray) {
            i.draw();
        }

    }

}
