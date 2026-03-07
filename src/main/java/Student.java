import java.util.logging.StreamHandler;

public class Student extends  Person{
    int age;
    String name;
    double grade = 0;

    public Student(String name, int age) {
        super(name, age);
    }


    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

public void printInfo (){
    System.out.println("Привет, МЕДВЕД!");
}
}
