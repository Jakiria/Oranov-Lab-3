import java.util.Random;

public class Drunkard {
    private int x = 0;
    private int y = 0;
    private int counter;
    private int selectedDestination = 0;
    private final int NORTH_DESTINATION_CONST = 0;
    private final int EAST_DESTINATION_CONST = 1;
    private final int SOUTH_DESTINATION_CONST = 2;
    private final int WEST_DESTINATION_CONST = 3;
    private final int MAX_DESTINATION_CONST = 4;
    private final int CHANGING_DESTINATIONS_VALUE_CONST = 1;

    public Drunkard(int counterValue) {
        this.counter = counterValue;
    }

    public int getCounter() {
        return this.counter;
    }

    public void drunkardWalk() {
        System.out.println("Начальное положение пьяницы: (" + this.x + ", " + "this.y" + ")");
        for (int i = 1; i <= this.counter; i++) {
            Random random = new Random();
            this.selectedDestination = random.nextInt(MAX_DESTINATION_CONST);
            switch(this.selectedDestination) {
                case NORTH_DESTINATION_CONST: {
                    this.y += CHANGING_DESTINATIONS_VALUE_CONST;
                    break;
                }
                case EAST_DESTINATION_CONST: {
                    this.x += CHANGING_DESTINATIONS_VALUE_CONST;
                    break;
                }
                case SOUTH_DESTINATION_CONST: {
                    this.y -= CHANGING_DESTINATIONS_VALUE_CONST;
                    break;
                }
                case WEST_DESTINATION_CONST: {
                    this.x -= CHANGING_DESTINATIONS_VALUE_CONST;
                    break;
                }
            }
            System.out.println("Шаг " + i + ": (" + this.x + ", " + this.y + ")");
        }
    }
}
