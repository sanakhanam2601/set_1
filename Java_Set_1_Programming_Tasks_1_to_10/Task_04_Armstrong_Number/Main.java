public class Main {
    public static void main(String[] args) {
        int number = 153, n = number;
        int digits = 0, sum = 0;

        if (n == 0) digits = 1;
        int temp = n;
        while (temp > 0) { digits++; temp /= 10; }

        n = number;
        while (n > 0) {
            int digit = n % 10;
            int power = 1;
            for (int i = 0; i < digits; i++) power *= digit;
            sum += power;
            n /= 10;
        }

        if (sum == number) System.out.println("Armstrong");
        else System.out.println("Not Armstrong");
    }
}