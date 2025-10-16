import java.util.Random;
import java.util.Scanner;

public class Main {
    public static final int SIZE = 8;

    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        int[][] colors = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                colors[i][j] = random.nextInt(256);
            }
        }
        System.out.println("Дана матрица: \n");
        printFiled(colors);
        System.out.println("\nВарианты поворота:\n" +
                "1. Поворот на 90 градусов\n" +
                "2. Поворот на 180 градусов\n" +
                "3. Поворот на 270 градусов\n");
        System.out.print("Введите вариант: ");
        String input = scanner.nextLine();
        flippingTheArray(input, colors);
        System.out.println();
    }

    public static void printFiled(int[][] colors) {
        for (int[] row : colors) {
            for (int cells : row) {
                System.out.format("%4d", cells);
            }
            System.out.println();
        }
    }

    public static void flippingTheArray(String input, int[][] colors) {
        int result = Integer.parseInt(input);
        if (result < 1 || result > 3) {
            System.out.println("Неверное значение! Введите 1, 2 или 3.");
            return;
        }
        int[][] rotatedColors = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                switch (result) {
                    case 1:
                        rotatedColors[i][j] = colors[SIZE - 1 - j][i];
                        break;
                    case 2:
                        rotatedColors[i][j] = colors[SIZE - 1 - i][SIZE - 1 - j];
                        break;
                    case 3:
                        rotatedColors[i][j] = colors[j][SIZE - 1 - i];
                        break;
                }
            }
        }
        System.out.println("\nРезультат:\n");
        printFiled(rotatedColors);
        System.out.println("\nПрограмма завершена!");
    }
}