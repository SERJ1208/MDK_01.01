import java.time.LocalDate;
import java.time.LocalTime;

public class Membership {
    private Client client;
    private MembershipType type;
    private LocalDate registrationDate;
    private LocalDate expirationDate;

    public Membership(Client client, MembershipType type, LocalDate expirationDate) {
        this.client = client;
        this.type = type;
        this.registrationDate = LocalDate.now();
        this.expirationDate = expirationDate;
    }

    // Проверка действительности абонемента
    public boolean isValid() {
        return LocalDate.now().isBefore(expirationDate) ||
                LocalDate.now().isEqual(expirationDate);
    }

    // Проверка доступа в текущее время
    public boolean hasAccessNow() {
        if (!isValid()) return false;

        int currentHour = LocalTime.now().getHour();
        return currentHour >= type.getStartHour() && currentHour < type.getEndHour();
    }

    // Проверка доступа к тренажерному залу
    public boolean hasGymAccess() {
        return type.hasGymAccess() && hasAccessNow();
    }

    // Проверка доступа к бассейну
    public boolean hasPoolAccess() {
        return type.hasPoolAccess() && hasAccessNow();
    }

    // Проверка доступа к групповым занятиям
    public boolean hasGroupClassAccess() {
        return type.hasGroupClassAccess() && hasAccessNow();
    }

    // Геттеры
    public Client getClient() { return client; }
    public MembershipType getType() { return type; }
    public LocalDate getRegistrationDate() { return registrationDate; }
    public LocalDate getExpirationDate() { return expirationDate; }

    @Override
    public String toString() {
        return client + " - " + type.getName() + " (до " + expirationDate + ")";
    }
}