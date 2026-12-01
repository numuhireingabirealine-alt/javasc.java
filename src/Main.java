public class Main {

    public static void main(String[] args) {

        // Parent object
        food food = new food(2027, 2025);

        //food.eatFood();

        // Child object
        Apple apple = new Apple(2027, 2025, true);

        apple.eatFood();

        apple.displayApple();
    }
}