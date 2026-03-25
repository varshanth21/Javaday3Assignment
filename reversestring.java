public class reversestring {

    public static String reverseWords(String s) {

        // Step 1: Trim spaces
        s = s.trim();

        // Step 2: Split by one or more spaces
        String[] words = s.split("\\s+");

        StringBuilder sb = new StringBuilder();

        // Step 3: Reverse order
        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]);

            // Add space except for last word
            if (i != 0) {
                sb.append(" ");
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        String input = "  the   sky is  blue  ";
        System.out.println("Reversed: " + reverseWords(input));
    }
}