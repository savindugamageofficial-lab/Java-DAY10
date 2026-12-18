import java.util.Random;

class RandomNumbers {
    public static void main(String[] args) {

        Random random = new Random();

        for (int i = 1; i <= 10; i++) {
            int number = random.nextInt(101);
            System.out.println(number);
        }
    }
}
