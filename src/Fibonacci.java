public class Fibonacci {
    private int fOldOne = 1; // переменная для первого числа в ряду Фибоначчи
    private int fOldTwo = 1; // переменная для второго числа в ряду Фибоначчи
    private int fNew; // переменная для хранения нового числа в ряду Фибоначчи
    private int fibCounter; // переменная для хранения числа итераций для расчёта ряда Фибоначчи

    public Fibonacci(int counterValue) { // конструктор класса (нужно ввести число итераций)
        this.fibCounter = counterValue;
    }

    public int fNew() { // метод для вывода последнего нового числа в ряду Фибоначче
        return this.fNew;
    }

    public int getFibCounter() { // метод для вывода числа итераций для расчёта ряда Фибоначчи
        return this.fibCounter;
    }

    public void fCount() { // метод для расчёта ряда Фибоначчи
        if (this.fibCounter < 1) { // если число итераций меньше единицы, то ряд не вычисляется
            System.out.println("Число итераций для чисел Фибоначчи слишком низкое!");
        } else { // иначе вычисляется
            System.out.println("Число итераций: " + this.fibCounter); // вывод числа итераций и первых чисел ряда Фибоначчи
            System.out.println("Начальные числа: \n" + this.fOldOne + "\n" + this.fOldTwo + "\n");
            for (int i = 0; i < this.fibCounter; i++) { // ряд Фибоначчи вычисляется до того, как указатель достигнет заданного числа итераций
                this.fNew = this.fOldOne + this.fOldTwo; // вычисление нового числа в ряду Фибоначчи
                System.out.println(this.fNew); // вывод нового числа в ряду Фибоначчи
                this.fOldTwo = this.fOldOne; // перестановка чисел в переменных (fOldTwo становится fOldOne, а fOldOne - fNew)
                this.fOldOne = this.fNew;
            }
        }
        System.out.println("Расчёт ряда Фибоначчи окончен.\n"); // конец метода
    }
}
