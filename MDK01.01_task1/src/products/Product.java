package products;

public class Product {
    private String name;
    private double proteins;
    private double fats;
    private double carbohydrates;
    private double calories;

    // Конструктор 1: все параметры
    public Product(String name, double proteins, double fats, double carbohydrates, double calories) {
        setName(name);
        setProteins(proteins);
        setFats(fats);
        setCarbohydrates(carbohydrates);
        setCalories(calories);
    }

    public Product(String name, double proteins, double fats, double carbohydrates) {
        this(name, proteins, fats, carbohydrates, calculateCalories(proteins, fats, carbohydrates));
    }

    public Product(String name, double calories) {
        this(name, 0, 0, 0, calories);
    }

    public Product(Product other) {
        this(other.name, other.proteins, other.fats, other.carbohydrates, other.calories);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название продукта не может быть пустым");
        }
        this.name = name;
    }

    public double getProteins() {
        return proteins;
    }

    public void setProteins(double proteins) {
        if (proteins < 0) {
            throw new IllegalArgumentException("Белки не могут быть отрицательными");
        }
        this.proteins = proteins;
    }

    public double getFats() {
        return fats;
    }

    public void setFats(double fats) {
        if (fats < 0) {
            throw new IllegalArgumentException("Жиры не могут быть отрицательными");
        }
        this.fats = fats;
    }

    public double getCarbohydrates() {
        return carbohydrates;
    }

    public void setCarbohydrates(double carbohydrates) {
        if (carbohydrates < 0) {
            throw new IllegalArgumentException("Углеводы не могут быть отрицательными");
        }
        this.carbohydrates = carbohydrates;
    }

    public double getCalories() {
        return calories;
    }

    public void setCalories(double calories) {
        if (calories < 0) {
            throw new IllegalArgumentException("Калории не могут быть отрицательными");
        }
        this.calories = calories;
    }

    private static double calculateCalories(double proteins, double fats, double carbohydrates) {
        return proteins * 4 + fats * 9 + carbohydrates * 4;
    }

    @Override
    public String toString() {
        return String.format("Продукт: %s (Б: %.1fг, Ж: %.1fг, У: %.1fг, Ккал: %.1f)",
                name, proteins, fats, carbohydrates, calories);
    }
}