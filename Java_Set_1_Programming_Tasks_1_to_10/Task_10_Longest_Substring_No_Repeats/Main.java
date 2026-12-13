import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        String str = "abcabcbb";
        HashMap<Character, Integer> lastSeen = new HashMap<>();
        int start = 0, maxLength = 0;

        for (int end = 0; end < str.length(); end++) {
            char ch = str.charAt(end);
            if (lastSeen.containsKey(ch) && lastSeen.get(ch) >= start)
                start = lastSeen.get(ch) + 1;

            lastSeen.put(ch, end);
            int length = end - start + 1;
            if (length > maxLength) maxLength = length;
        }

        System.out.println("Longest Substring Length = " + maxLength);
    }
}