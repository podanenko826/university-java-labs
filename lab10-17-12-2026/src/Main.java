import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        String filePath = "src/employees.txt";
        Set<String> employees = new TreeSet<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    employees.add(line.trim());
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file '" + filePath + "': " + e.getMessage());
            return;
        }

        System.out.println("Collection size: " + employees.size());

        System.out.println("\nStandard for loop:");
        String[] employeeArray = employees.toArray(new String[0]);
        for (int i = 0; i < employeeArray.length; i++) {
            System.out.println(employeeArray[i]);
        }

        System.out.println("\nForeach loop:");
        for (String employee : employees) {
            System.out.println(employee);
        }

        System.out.println("\nIterator interface:");
        Iterator<String> iterator = employees.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        String sampleEmployee = "Denys Podanenko";
        System.out.println("\nContains \"" + sampleEmployee + "\": " + employees.contains(sampleEmployee));
    }
}