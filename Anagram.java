public class Anagram {

    public static boolean isAnagram(String s1, String s2) {

        
        if (s1.length() != s2.length()) {
            return false;
        }

        
        int[] freq = new int[26]; 

      
        for (int i = 0; i < s1.length(); i++) {


            char c1 = s1.charAt(i);
            freq[c1 - 'a']++;

            char c2 = s2.charAt(i);
            freq[c2 - 'a']--;
        }

       
        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        String s1 = "listen";
        String s2 = "silent";

        if (isAnagram(s1, s2)) {
            System.out.println("Anagram");
        } else {
            System.out.println("Not Anagram");
        }
    }
}