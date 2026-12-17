import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class StudentsStreams {
    public static ArrayList<Student> loadStudents(String filePath) {
        ArrayList<Student> students = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(filePath), StandardCharsets.UTF_16))) {

            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split("\t");

                if (parts.length == 3) {
                    String surname = parts[0].trim();
                    String name = parts[1].trim();
                    int score = Integer.parseInt(parts[2].trim());
                    students.add(new Student(name, surname, score));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error loading students from '" + filePath + "': " + e.getMessage());
        }

        return students;
    }

    public static void main(String[] args) {
        ArrayList<Student> students = loadStudents("src/studentsEN.txt");

        System.out.println("Students with grade 5:");
        students.stream()
                .filter(s -> s.getScore() == 5)
                .forEach(System.out::println);

        double average = students.stream()
                .mapToInt(Student::getScore)
                .average()
                .orElse(0.0);
        System.out.printf("%nAverage grade of all students: %.2f%n", average);

        long countGradeFive = students.stream()
                .filter(s -> s.getScore() == 5)
                .count();
        System.out.println("Number of students with grade 5: " + countGradeFive);
    }
}
