package CSVFunctions;

import java.util.ArrayList;
import java.util.List;

public class Task1 {
    public static void main(String[] args) {
        List<StringBuilder> listStrings = new ArrayList<StringBuilder>();
        listStrings.add(new StringBuilder("Hello"));
        listStrings.add(new StringBuilder("My"));
        listStrings.add(new StringBuilder("Opoe"));
        listStrings.add(new StringBuilder("Loping"));

        System.out.println(listStrings.get(0));
    }
}
