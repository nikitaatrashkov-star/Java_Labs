import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class Lab2_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите числа через пробел: ");
        String input = scanner.nextLine();

        String[] numbers = input.trim().split("\\s+");

        System.out.println("\nОригинальный массив: " + Arrays.toString(numbers));

        String[] asc = numbers.clone();
        Arrays.sort(asc, new Comparator<String>() {
            @Override
            public int compare(String s1, String s2) {
                return Integer.compare(s1.length(), s2.length());
            }
        });
        System.out.println("По возрастанию длины: " + Arrays.toString(asc));

        String[] desc = numbers.clone();
        Arrays.sort(desc, new Comparator<String>() {
            @Override
            public int compare(String s1, String s2) {
                return Integer.compare(s2.length(), s1.length());
            }
        });
        System.out.println("По убыванию длины:    " + Arrays.toString(desc));

        scanner.close();
    }
}
