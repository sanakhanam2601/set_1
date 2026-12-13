public class Main {
    public static void main(String[] args) {
        int[] arr = {10, 20, 5, 8, 30};
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int x : arr) {
            if (x > largest) {
                second = largest;
                largest = x;
            } else if (x > second && x != largest) {
                second = x;
            }
        }

        if (second == Integer.MIN_VALUE)
            System.out.println("Second largest distinct element does not exist");
        else
            System.out.println("Second Largest = " + second);
    }
}