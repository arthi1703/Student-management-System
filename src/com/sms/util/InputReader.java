package com.sms.util;

import java.util.Scanner;

/** Reads and validates keyboard input. */
public class InputReader {
    private final Scanner scanner = new Scanner(System.in);

    public String line(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {          // input closed (Ctrl+D / Ctrl+Z)
            System.out.println("\nGoodbye!");
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }

    public int integer(String prompt, int min, int max) {
        while (true) {
            try {
                int value = Integer.parseInt(line(prompt));
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException ignored) { }
            System.out.println("  Enter a whole number from " + min + " to " + max + ".");
        }
    }

    public double decimal(String prompt, double min, double max) {
        while (true) {
            try {
                double value = Double.parseDouble(line(prompt));
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException ignored) { }
            System.out.println("  Enter a number from " + min + " to " + max + ".");
        }
    }

    public String text(String prompt) {
        while (true) {
            String value = line(prompt);
            if (!value.isEmpty() && !value.contains(",")) return value;
            System.out.println("  This cannot be empty or contain commas.");
        }
    }

    public String email(String prompt) {
        while (true) {
            String value = text(prompt);
            if (value.matches("[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+")) return value;
            System.out.println("  Enter a valid email, e.g. name@example.com");
        }
    }
}
