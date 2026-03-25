import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class html {

    public static void main(String[] args) {

        String html = "<a href=\"https://example.com\">Visit</a> " +
                      "<a class=\"link\" href=\"https://google.com\">Google</a>";

        String regex = "<a\\s+[^>]*href=\"([^\"]*)\"";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(html);

        while (matcher.find()) {
            System.out.println(matcher.group(1)); // Extract captured URL
        }
    }
}