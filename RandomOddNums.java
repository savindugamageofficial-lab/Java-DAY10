import java.util.Random;

class RandomOddNums {
    public static void main(String[] args) {

        Random random = new Random();

        for (int i = 1; i <= 50; i++) {
            int number = random.nextInt(101);
            if(number%2==1){System.out.println(number);
			}
        }
    }
}
