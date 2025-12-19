public class Fibonacci {
    private int fOldOne = 1;
    private int fOldTwo = 1;
    private int fNew;
    private int fibCounter;

    public Fibonacci(int counterValue) {
        this.fibCounter = counterValue;
    }

    public int fNew() {
        return this.fNew;
    }

    public int getFibCounter() {
        return this.fibCounter;
    }

    public void fCount() {
        if (this.fibCounter < 1) {
            System.out.println("Число итераций для чисел Фибоначчи слишком низкое!");
        } else {
            System.out.println("Число итераций: " + this.fibCounter);
            System.out.println("Начальные числа: \n" + this.fOldOne + "\n" + this.fOldTwo + "\n");
            for (int i = 0; i < this.fibCounter; i++) {
                this.fNew = this.fOldOne + this.fOldTwo;
                System.out.println(this.fNew);
                this.fOldTwo = this.fOldOne;
                this.fOldOne = this.fNew;
            }
        }
        System.out.println("Расчёт ряда Фибоначчи окончен.\n");
    }
}
