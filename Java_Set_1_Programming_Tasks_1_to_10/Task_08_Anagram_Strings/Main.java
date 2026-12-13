import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String first = "Dormitory";
        String second = "Dirty room";

        first = first.replaceAll("\\s+", "").toLowerCase();
        second = second.replaceAll("\\s+", "").toLowerCase();

        char[] a = first.toCharArray();
        char[] b = second.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);

        if (Arrays.equals(a, b)) System.out.println("Anagram");
        else System.out.println("Not Anagram");
    }
}