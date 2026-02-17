package task_number_2;

public class Student {
    protected String firstName;
    protected String lastName;
    protected String group;
    protected double averageMark;

    public Student(String firstName, String lastName, String group, double averageMark) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.group = group;
        this.averageMark = averageMark;
    }
    public int getScholarship(){
        if(averageMark == 5){
            return 5000;
        }else {
            return 3000;
        }
    }

    public String toString(){
        return "Имя: " + this.firstName + ", Фамилия:" + this.lastName + ", Группа:" + this.group + ", Средняя оценка:" + this.averageMark;
    }


}
