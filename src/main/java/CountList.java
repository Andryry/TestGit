import java.util.ArrayList;
import java.util.List;

public class CountList {

    Person person;


    public static void addPerson(Person person, List<? super Person> name){
        name.add(person);
        System.out.println(person + " add in array");
    }

}
