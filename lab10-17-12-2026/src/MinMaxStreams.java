import java.util.Arrays;
import java.util.Random;

public class MinMaxStreams {
    public static void main(String[] args) {
        int[] numbers = new Random().ints(10, 1, 101).toArray();

        System.out.print("Array elements: ");
        Arrays.stream(numbers).forEach(n -> System.out.print(n + " "));
        System.out.println();

        int min = Arrays.stream(numbers)
                .min()
                .orElseThrow(IllegalStateException::new);

        int max = Arrays.stream(numbers)
                .max()
                .orElseThrow(IllegalStateException::new);

        System.out.println("Smallest element: " + min);
        System.out.println("Largest element: " + max);
    }
}
