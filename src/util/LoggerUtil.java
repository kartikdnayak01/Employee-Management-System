package java.util;

import java.time.LocalDateTime;

public class LoggerUtil {

    public static void info(String message) {
        System.out.println("[INFO] " + LocalDateTime.now() + " - " + message);
    }

    public static void error(String message) {
        System.out.println("[ERROR] " + LocalDateTime.now() + " - " + message);
    }
}