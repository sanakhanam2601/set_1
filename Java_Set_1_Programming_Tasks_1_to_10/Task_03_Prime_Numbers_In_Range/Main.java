public class Main {
    public static void main(String[] args) {
        int start = 10, end = 30;
        for (int number = start; number <= end; number++) {
            boolean prime = number >= 2;
            for (int i = 2; i * i <= number && prime; i++) {
                if (number % i == 0) prime = false;
            }
            if (prime) System.out.print(number + " ");
        }
    }
}