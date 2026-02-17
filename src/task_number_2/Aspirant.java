package task_number_2;

import task_number_2.Student;

public class Aspirant extends Student {
    protected String nauchWork;


    public Aspirant(String firstName, String lastName, String group, double averageMark, String nauchWork) {
        super(firstName, lastName, group, averageMark);
        this.nauchWork = nauchWork;
    }
    @Override
    public int getScholarship(){
        if(averageMark == 5){
            return 7000;
        }else {
            return 4500;
        }
    }
    @Override
    public String toString(){
        return "Имя: " + this.firstName + ", Фамилия:" + this.lastName + ", Группа:" + this.group +
                ", Средняя оценка:" + this.averageMark + ", Научная работа:" + this.nauchWork;
    }

}
