import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задача P6.2: Ряд Фибоначчи.");
        System.out.println("Введите число итераций для расчёта ряда Фибоначчи:");
        Scanner scanner = new Scanner(System.in);
        int counter = scanner.nextInt();
        Fibonacci fibRow = new Fibonacci(counter);
        System.out.println("Число итераций для расчёта ряда Фибоначчи: " + fibRow.getFibCounter());
        fibRow.fCount();

        System.out.println("Задача P6.6: Прогулка пьяницы.)");
        Drunkard testDrunkard = new Drunkard(100);
        System.out.println("Число итераций для пьяницы: " + testDrunkard.getCounter());
        testDrunkard.drunkardWalk();
    }
}