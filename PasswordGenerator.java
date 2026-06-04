
import java.util.*;
import java.security.SecureRandom;

public class PasswordGenerator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SecureRandom random = new SecureRandom();

        int score = 0;

        System.out.println("Enter the desired length of the password:");
        int length = sc.nextInt();

        if (length >= 10) {
            score++;
        }

        System.out.println("Include uppercase letters? (Y/N)");
        boolean useUppercase = sc.next().equalsIgnoreCase("Y");
        if (useUppercase) score++;

        System.out.println("Include lowercase letters? (Y/N)");
        boolean useLowercase = sc.next().equalsIgnoreCase("Y");
        if (useLowercase) score++;

        System.out.println("Include digits? (Y/N)");
        boolean useDigits = sc.next().equalsIgnoreCase("Y");
        if (useDigits) score++;

        System.out.println("Include special characters? (Y/N)");
        boolean useSpecialChars = sc.next().equalsIgnoreCase("Y");
        if (useSpecialChars) score++;

        String uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lowercase = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String specialChars = "!@#$%^&*()";

        String pool = "";

        if (useUppercase) pool += uppercase;
        if (useLowercase) pool += lowercase;
        if (useDigits) pool += digits;
        if (useSpecialChars) pool += specialChars;

        if (pool.isEmpty()) {
            System.out.println("Error: At least one character type must be selected.");
            return;
        }

        
        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(pool.length());
            password.append(pool.charAt(index));
        }

        
        char[] arr = password.toString().toCharArray();

        for (int i = 0; i < arr.length; i++) {
            int j = random.nextInt(arr.length);

            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }

        
        String finalPassword = new String(arr);

        System.out.println("Generated Password: " + finalPassword);

        // Strength check
        if (score == 5) {
            System.out.println("Password is strong");
        } else if (score >= 3) {
            System.out.println("Password is medium");
        } else {
            System.out.println("Password is weak");
        }

        sc.close();
    }
}