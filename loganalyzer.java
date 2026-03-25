import java.util.*;
import java.util.regex.*;

public class loganalyzer {

    public static void main(String[] args) {

        String[] logs = {
            "[2023-10-27 14:32:01] [ERROR] User login failed for IP: 192.168.0.155 - Timeout",
            "[2023-10-27 14:35:22] [INFO] User logged in from IP: 192.168.0.101",
            "[2023-10-27 14:40:10] [ERROR] Database connection failed for IP: 192.168.0.155",
            "[2023-10-27 14:50:45] [WARN] High memory usage from IP: 192.168.0.200",
            "[2023-10-27 15:00:00] [ERROR] Request failed for IP: 192.168.0.201"
        };

        String regex = "\\[(.*?)\\] \\[(.*?)\\].*?IP: (\\d+\\.\\d+\\.\\d+\\.\\d+)";
        Pattern pattern = Pattern.compile(regex);

        int errorCount = 0;
        Set<String> errorIPs = new HashSet<>();

        for (String log : logs) {

            Matcher matcher = pattern.matcher(log);

            if (matcher.find()) {

                String dateTime = matcher.group(1);
                String level = matcher.group(2);
                String ip = matcher.group(3);

                // Debug (optional)
                // System.out.println(dateTime + " | " + level + " | " + ip);

                if (level.equals("ERROR")) {
                    errorCount++;
                    errorIPs.add(ip);
                }
            }
        }

        // Final Output
        System.out.println("===== Log Summary =====");
        System.out.println("Total ERROR logs: " + errorCount);

        System.out.println("Unique IPs causing errors:");
        for (String ip : errorIPs) {
            System.out.println(ip);
        }
    }
}