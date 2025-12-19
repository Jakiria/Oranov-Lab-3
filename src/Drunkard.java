import java.util.Random;

public class Drunkard {
    private int x = 0; // переменная для хранения перемещений пьяницы на запад/восток
    private int y = 0; // переменная для хранения перемещений пьяницы на север/юг
    private int counter; // переменная для хранения числа итераций расчёта прогулки пьяницы
    private int selectedDestination = 0; // переменная для хранения значения выбранного пьяницей направления перемещения
    private final int NORTH_DESTINATION_CONST = 0; // константа значения севера
    private final int EAST_DESTINATION_CONST = 1; // константа значения востока
    private final int SOUTH_DESTINATION_CONST = 2; // константа значения юга
    private final int WEST_DESTINATION_CONST = 3; // константа значения запада
    private final int MAX_DESTINATION_CONST = 4; // константа максимального значения для вычисления случайного значения направления перемещения
    private final int CHANGING_DESTINATIONS_VALUE_CONST = 1; // константа значения для перемещения пьяницы

    public Drunkard(int counterValue) { // конструктор класса (принимает число итераций)
        this.counter = counterValue;
    }

    public int getCounter() { // метод для вывода числа итераций прогулки пьяницы
        return this.counter;
    }

    public void drunkardWalk() { // метод расчёта прогулки пьяницы
        System.out.println("Начальное положение пьяницы: (" + this.x + ", " + "this.y" + ")");
        for (int i = 1; i <= this.counter; i++) { // расчёт осуществляется в цикле
            Random random = new Random(); // переменная класса Random (нужна для случайного определения направления)
            this.selectedDestination = random.nextInt(MAX_DESTINATION_CONST); // определение направления движения (значения: от 0 до 3)
            switch(this.selectedDestination) { // конструкция switch-case для определения изменений координат
                case NORTH_DESTINATION_CONST: { // север: увеличение y
                    this.y += CHANGING_DESTINATIONS_VALUE_CONST;
                    break;
                }
                case EAST_DESTINATION_CONST: { // восток: увеличение x
                    this.x += CHANGING_DESTINATIONS_VALUE_CONST;
                    break;
                }
                case SOUTH_DESTINATION_CONST: { // юг: уменьшение y
                    this.y -= CHANGING_DESTINATIONS_VALUE_CONST;
                    break;
                }
                case WEST_DESTINATION_CONST: { // запад: уменьшение x
                    this.x -= CHANGING_DESTINATIONS_VALUE_CONST;
                    break;
                }
            }
            // вывод текущих координат после изменения их значений
            System.out.println("Шаг " + i + ": (" + this.x + ", " + this.y + ")");
        }
    }
}
