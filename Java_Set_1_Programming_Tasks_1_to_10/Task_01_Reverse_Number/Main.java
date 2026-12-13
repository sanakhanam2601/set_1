public class Main {
    public static void main(String[] args) {
        int number = 12345, n = number, reverse = 0;
        while (n != 0) {
            int digit = n % 10;
            reverse = reverse * 10 + digit;
            n /= 10;
        }
        System.out.println("Reverse = " + reverse);
    }
}