import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URL;

public class Main {
    public static void main(String[] args) {
        String userDigits;

        try (BufferedReader consoleReader = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.print("Enter the first three digits of your bank account: ");
            userDigits = consoleReader.readLine().trim();

            if (!userDigits.matches("\\d{3}")) {
                System.out.println("Invalid input. Please enter exactly 3 digits.");
                return;
            }

            URL url = URI.create("https://ewib.nbp.pl/plewibnra?dokNazwa=plewibnra.txt").toURL();

            try (BufferedReader fileReader = new BufferedReader(new InputStreamReader(url.openStream(), "Cp1250"))) {
                String line;
                boolean isFound = false;

                while ((line = fileReader.readLine()) != null) {
                    if (line.isBlank()) continue;

                    String[] parts = line.trim().split("\\s+", 2);

                    if (parts.length == 2 && parts[0].equals(userDigits)) {
                        String bankNumber = parts[0];
                        String bankName = parts[1];

                        System.out.println("Abbreviated bank number: " + bankNumber);
                        System.out.println("The account is in: " + bankName);
                        isFound = true;
                        break;
                    }
                }

                if (!isFound) {
                    System.out.println("No bank found with code: " + userDigits);
                }
            }

        } catch (IOException e) {
            System.out.println("IO Error: " + e);
            e.printStackTrace();
        }
    }
}