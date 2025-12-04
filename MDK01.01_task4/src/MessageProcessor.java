import java.util.*;
import java.util.stream.Collectors;

// Enum для приоритетов сообщений
enum Priority {
    LOW, MEDIUM, HIGH, URGENT
}

// Класс сообщения
class Message {
    private Priority priority;
    private int code;
    private String text;

    public Message(Priority priority, int code, String text) {
        this.priority = priority;
        this.code = code;
        this.text = text;
    }

    // Геттеры
    public Priority getPriority() { return priority; }
    public int getCode() { return code; }
    public String getText() { return text; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Message message = (Message) o;
        return code == message.code &&
                priority == message.priority &&
                Objects.equals(text, message.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(priority, code, text);
    }

    @Override
    public String toString() {
        return String.format("Message{priority=%s, code=%d, text='%s'}",
                priority, code, text);
    }
}

// Вспомогательный класс для генерации сообщений
class MessageGenerator {
    private static final String[] SAMPLE_TEXTS = {
            "Hello world", "Important notification", "System alert",
            "Meeting reminder", "Server update", "Security warning",
            "Backup completed", "Error detected", "Task finished",
            "New message received", "System shutdown", "Maintenance required"
    };

    private static final Random random = new Random();

    public static List<Message> generateMessages(int count) {
        List<Message> messages = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            Priority priority = Priority.values()[random.nextInt(Priority.values().length)];
            int code = random.nextInt(10) + 1; // коды от 1 до 10
            String text = SAMPLE_TEXTS[random.nextInt(SAMPLE_TEXTS.length)];
            messages.add(new Message(priority, code, text));
        }
        return messages;
    }
}

// Основной класс для работы с коллекцией сообщений
class MessageProcessor {
    private List<Message> messages;

    public MessageProcessor(List<Message> messages) {
        this.messages = new ArrayList<>(messages);
    }

    // Метод 3: Вернуть только неповторяющиеся сообщения в порядке добавления
    public List<Message> getUniqueMessagesInOrder() {
        Set<Message> seen = new HashSet<>();
        List<Message> uniqueMessages = new ArrayList<>();

        for (Message message : messages) {
            if (seen.add(message)) {
                uniqueMessages.add(message);
            }
        }
        return uniqueMessages;
    }

    // Метод 4: Удалить сообщения с заданным приоритетом
    public void removeMessagesByPriority(Priority priority) {
        System.out.println("До удаления приоритета " + priority + ":");
        printMessages();

        messages.removeIf(message -> message.getPriority() == priority);

        System.out.println("\nПосле удаления приоритета " + priority + ":");
        printMessages();
    }

    // Метод 5: Оставить только сообщения с заданным приоритетом
    public void keepOnlyPriority(Priority priority) {
        System.out.println("До оставления только приоритета " + priority + ":");
        printMessages();

        messages.removeIf(message -> message.getPriority() != priority);

        System.out.println("\nПосле оставления только приоритета " + priority + ":");
        printMessages();
    }

    // Метод 6: Подсчитать количество сообщений по приоритетам
    public void countMessagesByPriority() {
        Map<Priority, Long> countByPriority = messages.stream()
                .collect(Collectors.groupingBy(Message::getPriority, Collectors.counting()));

        System.out.println("\nКоличество сообщений по приоритетам:");
        countByPriority.forEach((priority, count) ->
                System.out.println(priority + ": " + count));
    }

    // Метод 7: Подсчитать количество сообщений по кодам
    public void countMessagesByCode() {
        Map<Integer, Long> countByCode = messages.stream()
                .collect(Collectors.groupingBy(Message::getCode, Collectors.counting()));

        System.out.println("\nКоличество сообщений по кодам:");
        countByCode.forEach((code, count) ->
                System.out.println("Код " + code + ": " + count));
    }

    // Метод 8: Подсчитать количество уникальных сообщений
    public void countUniqueMessages() {
        long uniqueCount = messages.stream().distinct().count();
        System.out.println("\nКоличество уникальных сообщений: " + uniqueCount);
    }

    private void printMessages() {
        messages.forEach(System.out::println);
    }

    // Главный метод для демонстрации
    public static void main(String[] args) {
        // Генерация 20 случайных сообщений
        List<Message> generatedMessages = MessageGenerator.generateMessages(20);
        MessageProcessor processor = new MessageProcessor(generatedMessages);

        System.out.println("=== Все сгенерированные сообщения ===");
        generatedMessages.forEach(System.out::println);

        System.out.println("\n=== Уникальные сообщения в порядке добавления ===");
        processor.getUniqueMessagesInOrder().forEach(System.out::println);

        System.out.println("\n=== Удаление сообщений с высоким приоритетом ===");
        processor.removeMessagesByPriority(Priority.HIGH);

        System.out.println("\n=== Оставление только срочных сообщений ===");
        processor.keepOnlyPriority(Priority.URGENT);

        processor.countMessagesByPriority();
        processor.countMessagesByCode();
        processor.countUniqueMessages();
    }
}