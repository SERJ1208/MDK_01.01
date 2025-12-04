import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // Создаем фитнес-клуб
        Fitness fitness = new Fitness();

        // Создаем клиентов
        Client client1 = new Client("Иван", "Петров", 1990);
        Client client2 = new Client("Мария", "Сидорова", 1985);
        Client client3 = new Client("Алексей", "Иванов", 1995);
        Client client4 = new Client("Елена", "Кузнецова", 2000);

        // Создаем абонементы
        Membership singleMembership = new Membership(client1, MembershipType.SINGLE, LocalDate.now().plusDays(1));
        Membership dayMembership = new Membership(client2, MembershipType.DAY, LocalDate.now().plusMonths(1));
        Membership fullMembership = new Membership(client3, MembershipType.FULL, LocalDate.now().plusMonths(6));
        Membership expiredMembership = new Membership(client4, MembershipType.FULL, LocalDate.now().minusDays(1));

        // Тестируем регистрацию в зонах
        System.out.println("=== Тестирование регистрации ===");

        // Успешные регистрации
        fitness.registerInGym(singleMembership);
        fitness.registerInPool(singleMembership);
        fitness.registerInGym(dayMembership);
        fitness.registerInGroupClass(dayMembership);
        fitness.registerInGym(fullMembership);
        fitness.registerInPool(fullMembership);
        fitness.registerInGroupClass(fullMembership);

        // Неуспешные регистрации
        fitness.registerInPool(dayMembership); // Нет доступа в бассейн
        fitness.registerInGym(expiredMembership); // Просроченный абонемент

        // Показываем текущих посетителей
        fitness.showCurrentVisitors();

        // Закрываем клуб
        fitness.closeClub();

        // Проверяем, что все вышли
        fitness.showCurrentVisitors();
    }
}