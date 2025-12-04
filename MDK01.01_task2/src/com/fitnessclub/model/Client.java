import java.time.Year;

public class Client {
    private String firstName;
    private String lastName;
    private int birthYear;

    public Client(String firstName, String lastName, int birthYear) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthYear = birthYear;
    }

    // Геттеры
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int getBirthYear() { return birthYear; }
    public int getAge() { return Year.now().getValue() - birthYear; }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + getAge() + " лет)";
    }
}