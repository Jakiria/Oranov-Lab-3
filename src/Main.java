import java.util.Scanner;

public class Main { // основная часть
    public static void main(String[] args) {
        System.out.println("Задача P6.2: Ряд Фибоначчи."); // обозначение задачи
        System.out.println("Введите число итераций для расчёта ряда Фибоначчи:");
        Scanner scanner = new Scanner(System.in);
        int counter = scanner.nextInt(); // ввод числа итераций для ряда Фибоначчи
        Fibonacci fibRow = new Fibonacci(counter); // инициализация переменной класса Fibonacci
        System.out.println("Число итераций для расчёта ряда Фибоначчи: " + fibRow.getFibCounter());
        fibRow.fCount(); // вывод числа итераций и начало расчёта ряда Фибоначчи

        System.out.println("Задача P6.6: Прогулка пьяницы.)"); // обозначение задачи
        Drunkard testDrunkard = new Drunkard(100); // инициализация переменной класса Drunkard (число итераций: 100)
        System.out.println("Число итераций для пьяницы: " + testDrunkard.getCounter());
        testDrunkard.drunkardWalk(); // вывод числа итераций и начало расчёта прогулки пьяницы
    }
}