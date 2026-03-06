import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Person p = new Person("Pitr", 56);
        List <Person> coutPers = new ArrayList<>();
        CountList.addPerson(p,coutPers);
    }
}
