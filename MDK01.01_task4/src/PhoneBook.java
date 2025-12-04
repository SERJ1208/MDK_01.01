import java.util.*;

public class PhoneBook {
    private Map<String, String> nameToPhone = new HashMap<>();
    private Map<String, String> phoneToName = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);

    public void start() {
        System.out.println("Phone Book started. Enter name, phone number, or LIST");

        while (true) {
            System.out.print("Enter input: ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("LIST")) {
                listContacts();
            } else if (input.equalsIgnoreCase("EXIT")) {
                System.out.println("Goodbye!");
                break;
            } else {
                processInput(input);
            }
        }
    }

    private void processInput(String input) {
        // Проверяем, является ли ввод номером телефона (содержит только цифры)
        if (input.matches("\\d+")) {
            processPhoneNumber(input);
        } else {
            processName(input);
        }
    }

    private void processName(String name) {
        if (nameToPhone.containsKey(name)) {
            // Имя существует - выводим информацию
            System.out.println("Contact found: " + name + " - " + nameToPhone.get(name));
        } else {
            // Новое имя - запрашиваем номер
            System.out.print("Enter phone number for " + name + ": ");
            String phone = scanner.nextLine().trim();
            addContact(name, phone);
        }
    }

    private void processPhoneNumber(String phone) {
        if (phoneToName.containsKey(phone)) {
            // Номер существует - выводим информацию
            System.out.println("Contact found: " + phoneToName.get(phone) + " - " + phone);
        } else {
            // Новый номер - запрашиваем имя
            System.out.print("Enter name for phone number " + phone + ": ");
            String name = scanner.nextLine().trim();
            addContact(name, phone);
        }
    }

    private void addContact(String name, String phone) {
        nameToPhone.put(name, phone);
        phoneToName.put(phone, name);
        System.out.println("Contact added: " + name + " - " + phone);
    }

    private void listContacts() {
        if (nameToPhone.isEmpty()) {
            System.out.println("Phone book is empty.");
        } else {
            System.out.println("Phone book contacts (alphabetical order):");
            nameToPhone.entrySet().stream()
                    .sorted(Map.Entry.comparingByKey())
                    .forEach(entry ->
                            System.out.println(entry.getKey() + " - " + entry.getValue()));
        }
    }

    public static void main(String[] args) {
        new PhoneBook().start();
    }
}