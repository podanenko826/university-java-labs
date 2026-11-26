package pl.edu.vistula;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    static void main() {
//        GetGradeFiveStudents getGradeFiveStudents = new GetGradeFiveStudents();
//
//        getGradeFiveStudents.call();

        String regex = "^(MON|TUE|WED|THU|FRI) " +
                "([01][0-9]|2[0-3]):([0-5][0-9])-([01][0-9]|2[0-3]):([0-5][0-9]) " +
                "([0-9]{3}) " +
                "([A-Z][a-zA-Z]+(?: [a-zA-Z]+)*)$";

        Pattern pattern = Pattern.compile(regex);

        try (BufferedReader br = new BufferedReader(new FileReader("lessons.txt", StandardCharsets.UTF_8))) {
            String line;

            while ((line = br.readLine()) != null) {
                Matcher matcher = pattern.matcher(line);
                boolean isValid = false;

                if (matcher.matches()) {
                    int startHour = Integer.parseInt(matcher.group(2));
                    int startMin = Integer.parseInt(matcher.group(3));
                    int endHour = Integer.parseInt(matcher.group(4));
                    int endMin = Integer.parseInt(matcher.group(5));

                    int startTotalMinutes = startHour * 60 + startMin;
                    int endTotalMinutes = endHour * 60 + endMin;

                    if (endTotalMinutes > startTotalMinutes) {
                        isValid = true;
                    }
                }

                if (isValid) {
                    System.out.println("VALID: " + line);
                } else {
                    System.out.println("INVALID: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
