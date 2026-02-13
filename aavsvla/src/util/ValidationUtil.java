package util;

public class ValidationUtil {

    public static boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        return email.contains("@") && email.contains(".");
    }

    public static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    public static boolean isPositiveNumber(int number) {
        return number > 0;
    }

    public static boolean isValidSchedule(String schedule) {
        return schedule != null && !schedule.trim().isEmpty();
    }
}