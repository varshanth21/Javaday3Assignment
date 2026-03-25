import java.util.HashSet;
import java.util.Set;

public class substring {
    public static int lensubstring(String s){
        Set<Character> a = new HashSet<>();
         int maxlength = 0;
         int left =0;

         for(int right = 0; right< s.length();right++){

            while(a.contains(s.charAt(right))){
                a.remove(s.charAt(left));
                left++;
            }
            a.add(s.charAt(right));
            maxlength = Math.max(maxlength, right - left + 1);
         }

         return maxlength;
    }

        public static void main(String[] args) {
            String s ="abcabcc";
            System.err.println("substring " + lensubstring(s));
        }
}
