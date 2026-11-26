package pl.edu.vistula;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class GetGradeFiveStudents {

    public String[] call() {
        String[] matchingLines = new String[0];

        Pattern pattern = Pattern.compile("\\b5\\b");

        try (BufferedReader br = new BufferedReader(new FileReader("studentsEN.txt", StandardCharsets.UTF_16))) {
            String line;

            while ((line = br.readLine()) != null) {
                if (!line.isBlank()) {
                    Matcher matcher = pattern.matcher(line.trim());

                    if (matcher.find()) {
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

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("grade5_students.txt", StandardCharsets.UTF_8))) {
            for (String matchingLine : matchingLines) {
                writer.write(matchingLine);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Write Error: " + e);
            e.printStackTrace();
        }

        return matchingLines;
    }
}
