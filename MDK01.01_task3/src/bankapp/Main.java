// Main.java
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Client> clients = new ArrayList<>();

        try {
            // Создание 5 базовых клиентов
            System.out.println("=== СОЗДАНИЕ БАЗОВЫХ КЛИЕНТОВ ===");
            for (int i = 1; i <= 5; i++) {
                BasicClient client = new BasicClient(
                        "Базовый Клиент " + i,
                        String.format("%020d", 1000000000L + i)
                );
                clients.add(client);
                System.out.println("Создан: " + client.getAccount().getFullName());
            }

            // Создание 5 премиум клиентов
            System.out.println("\n=== СОЗДАНИЕ ПРЕМИУМ КЛИЕНТОВ ===");
            for (int i = 1; i <= 5; i++) {
                PremiumClient client = new PremiumClient(
                        "Премиум Клиент " + i,
                        String.format("%020d", 2000000000L + i)
                );
                clients.add(client);
                System.out.println("Создан: " + client.getAccount().getFullName());
            }

            // Создание 5 VIP клиентов
            System.out.println("\n=== СОЗДАНИЕ VIP КЛИЕНТОВ ===");
            for (int i = 1; i <= 5; i++) {
                VIPClient client = new VIPClient(
                        "VIP Клиент " + i,
                        String.format("%020d", 3000000000L + i)
                );
                clients.add(client);
                System.out.println("Создан: " + client.getAccount().getFullName());
            }

            // Демонстрация функционала
            System.out.println("\n=== ДЕМОНСТРАЦИЯ ФУНКЦИОНАЛА ===");

            // Пополнение счетов
            System.out.println("\n--- Пополнение счетов ---");
            for (Client client : clients) {
                client.getAccount().deposit(5000);
                System.out.printf("Пополнен счет %s на 5000 рублей%n",
                        client.getAccount().getFullName());
            }

            // Оплата услуг разными суммами
            System.out.println("\n--- Оплата услуг ---");

            // Малый платеж (500 руб)
            System.out.println("Малый платеж (500 руб):");
            clients.get(0).payForService(500); // Базовый
            clients.get(5).payForService(500); // Премиум
            clients.get(10).payForService(500); // VIP

            // Средний платеж (15000 руб)
            System.out.println("\nСредний платеж (15000 руб):");
            clients.get(1).payForService(15000); // Базовый
            clients.get(6).payForService(15000); // Премиум
            clients.get(11).payForService(15000); // VIP

            // Крупный платеж (150000 руб)
            System.out.println("\nКрупный платеж (150000 руб):");
            try {
                clients.get(2).payForService(150000); // Базовый
                clients.get(7).payForService(150000); // Премиум
                clients.get(12).payForService(150000); // VIP
            } catch (BankingOperationException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }

            // Перевод между счетами
            System.out.println("\n--- Перевод между счетами ---");
            try {
                clients.get(0).getAccount().transfer(
                        clients.get(1).getAccount(), 1000
                );
                System.out.println("Перевод выполнен успешно");
            } catch (BankingOperationException e) {
                System.out.println("Ошибка перевода: " + e.getMessage());
            }

            // Применение ежемесячной платы
            System.out.println("\n--- Ежемесячная плата ---");
            for (Client client : clients) {
                client.applyMonthlyFee();
            }

            // Вывод информации о всех клиентах
            System.out.println("\n=== ИНФОРМАЦИЯ О КЛИЕНТАХ ===");
            for (Client client : clients) {
                client.displayInfo();
                System.out.println("---");
            }

            // Тестирование исключений
            System.out.println("\n=== ТЕСТИРОВАНИЕ ИСКЛЮЧЕНИЙ ===");

            // Попытка создать счет с невалидным номером
            try {
                new BasicClient("Тест", "123");
            } catch (BankingOperationException e) {
                System.out.println("Поймано исключение: " + e.getMessage());
            }

            // Попытка снять больше чем есть
            try {
                clients.get(0).getAccount().withdraw(1000000);
            } catch (BankingOperationException e) {
                System.out.println("Поймано исключение: " + e.getMessage());
            }

        } catch (BankingOperationException e) {
            System.out.println("Критическая ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}