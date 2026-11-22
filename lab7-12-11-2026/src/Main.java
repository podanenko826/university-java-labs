import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        int[] numbers = new int[]{10, 9, 8, 7, 6, 5, 4, 3, 2, 1};

        int counter = 0;

        System.out.println("Before: " + Arrays.toString(numbers));


        boolean toSort = true;
        for (int i = 1; i < numbers.length && toSort; i++) {
            counter++;
            toSort = false;

            for (int j = 0; j < numbers.length-i; j++) {
                counter++;

                if (numbers[j] > numbers[j + 1]) {
                    counter++;

                    int secondNumber = numbers[j + 1];

                    numbers[j + 1] = numbers[j];
                    numbers[j] = secondNumber;

                    toSort = true;
                }
            }
        }

        System.out.println("After: " + Arrays.toString(numbers));
        System.out.println("Number of actions: " + counter);

    }
}