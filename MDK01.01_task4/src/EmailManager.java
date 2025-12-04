import java.util.*;
import java.util.regex.Pattern;

public class EmailManager {
    private Set<String> emailSet = new HashSet<>();
    private Scanner scanner = new Scanner(System.in);

    // Регулярное выражение для проверки email
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public void start() {
        System.out.println("Email Manager started. Commands: add, list, exit");

        while (true) {
            System.out.print("Enter command: ");
            String command = scanner.nextLine().trim().toLowerCase();

            switch (command) {
                case "add":
                    addEmail();
                    break;
                case "list":
                    listEmails();
                    break;
                case "exit":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Unknown command. Use: add, list, exit");
            }
        }
    }

    private void addEmail() {
        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();

        if (isValidEmail(email)) {
            if (emailSet.add(email)) {
                System.out.println("Email added successfully.");
            } else {
                System.out.println("Email already exists.");
            }
        } else {
            System.out.println("Invalid email format. Please try again.");
        }
    }

    private void listEmails() {
        if (emailSet.isEmpty()) {
            System.out.println("No emails in the list.");
        } else {
            System.out.println("Email list:");
            emailSet.forEach(System.out::println);
        }
    }

    private boolean isValidEmail(String email) {
        return EMAIL_PATTERN.matcher(email).matches();
    }

    public static void main(String[] args) {
        new EmailManager().start();
    }
}