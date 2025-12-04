import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Fitness {
    private List<Membership> gymMembers;
    private List<Membership> poolMembers;
    private List<Membership> groupClassMembers;

    private static final int GYM_CAPACITY = 50;
    private static final int POOL_CAPACITY = 20;
    private static final int GROUP_CLASS_CAPACITY = 10;

    public Fitness() {
        this.gymMembers = new ArrayList<>();
        this.poolMembers = new ArrayList<>();
        this.groupClassMembers = new ArrayList<>();
    }

    // Регистрация клиента в зоне
    public boolean registerInGym(Membership membership) {
        if (!membership.hasGymAccess()) {
            System.out.println("Отказ: " + membership.getClient() + " нет доступа в тренажерный зал");
            return false;
        }

        if (gymMembers.size() >= GYM_CAPACITY) {
            System.out.println("Отказ: тренажерный зал заполнен");
            return false;
        }

        if (gymMembers.contains(membership)) {
            System.out.println("Отказ: " + membership.getClient() + " уже в тренажерном зале");
            return false;
        }

        gymMembers.add(membership);
        System.out.println(membership.getClient() + " зашел в тренажерный зал");
        return true;
    }

    public boolean registerInPool(Membership membership) {
        if (!membership.hasPoolAccess()) {
            System.out.println("Отказ: " + membership.getClient() + " нет доступа в бассейн");
            return false;
        }

        if (poolMembers.size() >= POOL_CAPACITY) {
            System.out.println("Отказ: бассейн заполнен");
            return false;
        }

        if (poolMembers.contains(membership)) {
            System.out.println("Отказ: " + membership.getClient() + " уже в бассейне");
            return false;
        }

        poolMembers.add(membership);
        System.out.println(membership.getClient() + " зашел в бассейн");
        return true;
    }

    public boolean registerInGroupClass(Membership membership) {
        if (!membership.hasGroupClassAccess()) {
            System.out.println("Отказ: " + membership.getClient() + " нет доступа на групповые занятия");
            return false;
        }

        if (groupClassMembers.size() >= GROUP_CLASS_CAPACITY) {
            System.out.println("Отказ: групповые занятия заполнены");
            return false;
        }

        if (groupClassMembers.contains(membership)) {
            System.out.println("Отказ: " + membership.getClient() + " уже на групповых занятиях");
            return false;
        }

        groupClassMembers.add(membership);
        System.out.println(membership.getClient() + " зашел на групповые занятия");
        return true;
    }

    // Закрытие клуба - все покидают залы
    public void closeClub() {
        System.out.println("\nФитнес-клуб закрывается! Все покидают залы.");
        gymMembers.clear();
        poolMembers.clear();
        groupClassMembers.clear();
        System.out.println("Все клиенты вышли из фитнес-клуба.");
    }

    // Показать текущих посетителей
    public void showCurrentVisitors() {
        System.out.println("\n=== Текущие посетители ===");
        System.out.println("Тренажерный зал (" + gymMembers.size() + "/" + GYM_CAPACITY + "):");
        gymMembers.forEach(m -> System.out.println("  - " + m));

        System.out.println("Бассейн (" + poolMembers.size() + "/" + POOL_CAPACITY + "):");
        poolMembers.forEach(m -> System.out.println("  - " + m));

        System.out.println("Групповые занятия (" + groupClassMembers.size() + "/" + GROUP_CLASS_CAPACITY + "):");
        groupClassMembers.forEach(m -> System.out.println("  - " + m));
    }

    // Геттеры
    public List<Membership> getGymMembers() { return gymMembers; }
    public List<Membership> getPoolMembers() { return poolMembers; }
    public List<Membership> getGroupClassMembers() { return groupClassMembers; }
}