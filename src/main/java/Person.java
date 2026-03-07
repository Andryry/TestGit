public class Person {
    String name;
    int age;
    String surname;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;

    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    public void sayHello (){
        System.out.printf("Привет! Меня зовут %s, мне исполнилось %d", name,age);
    }


}
