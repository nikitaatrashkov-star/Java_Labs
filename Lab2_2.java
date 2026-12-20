import java.util.Random;
import java.util.Scanner;

public class Lab2_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите размерность матрицы n: ");
        int n = scanner.nextInt();

        System.out.print("Введите сдвиг k: ");
        int k = scanner.nextInt();

        int[][] matrix = new int[n][n];
        Random random = new Random();
        System.out.println("\nИсходная матрица:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = random.nextInt(2 * n + 1) - n;
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }

        k = k % n;

        int[][] shiftedMatrix = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                shiftedMatrix[i][(j + k) % n] = matrix[i][j];
            }
        }

        System.out.println("\nМатрица после сдвига вправо на " + k + " позиций:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%4d", shiftedMatrix[i][j]);
            }
            System.out.println();
        }

        scanner.close();
    }
}
