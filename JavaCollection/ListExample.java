
package JavaCollection;

import java.util.ArrayList;
import java.util.List;

// List (Ordered, allows duplicates)
// ArrayList and LinkedList

public class ListExample {
    public static void main(String[] args) {

        List<String> users = new ArrayList<>();

        users.add("Rathana");
        users.add("Ya");
        users.add("Mesa");

        users.remove(2);

        System.out.println(users);
    }
}
