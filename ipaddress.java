import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ipaddress {

    public static boolean isValidIP(String ip) {

        String regex = "^(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)(\\.(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)){3}$";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(ip);

        return matcher.matches();
    }

    public static void main(String[] args) {

        String ip = "192.168.1.1";

        if (isValidIP(ip)) {
            System.out.println("Valid IP");
        } else {
            System.out.println("Invalid IP");
        }
    }
}