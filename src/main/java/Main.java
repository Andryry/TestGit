import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Person p = new Person("Pitr", 56);
        List <? super Person> coutPers = new ArrayList<>();
        CountList.addPerson(p,coutPers);
        Person nana = new Person("Nana-Banana",23);
        CountList.addPerson(nana,coutPers);
        Person nana1 = new Person("Nana",23);
        CountList.addPerson(nana1,coutPers);

        for (Object a : coutPers) {
            System.out.println(a);
        }


    }
}
