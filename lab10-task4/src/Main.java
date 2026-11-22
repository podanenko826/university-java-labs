import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

public class Main {
    public static void main(String[] args) {
        String[] matchingLines = new String[0];

        try (BufferedReader br = new BufferedReader(new FileReader("studentsEN.txt", StandardCharsets.UTF_16))) {
            String line;

            while ((line = br.readLine()) != null) {
                if (!line.isBlank()) {
                    String[] lineParts = line.trim().split("\\s+");

                    if (Integer.parseInt(lineParts[lineParts.length - 1]) == 5) {
                        matchingLines = Arrays.copyOf(matchingLines, matchingLines.length + 1);
                        matchingLines[matchingLines.length - 1] = line.trim();
                    }
                }
            }

            System.out.println(Arrays.toString(matchingLines));

        } catch (IOException e) {
            System.out.println("IO Error " + e);
            e.printStackTrace();
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("grade5_students.txt", StandardCharsets.UTF_8))) {
            for (String matchingLine : matchingLines) {
                bw.write(matchingLine);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Write Error: " + e);
            e.printStackTrace();
        }
    }
}