package products;

public class Application {
    public static void main(String[] args) {
        System.out.println("=== ПРОГРАММА ДЛЯ УЧЕТА ПРОДУКТОВ ===\n");

        MyProducts myDiet = new MyProducts(100, 70, 300, 2000);

        System.out.println("Ограничения диеты:");
        System.out.printf("- Максимум белков: %.1fг%n", myDiet.getMaxProteins());
        System.out.printf("- Максимум жиров: %.1fг%n", myDiet.getMaxFats());
        System.out.printf("- Максимум углеводов: %.1fг%n", myDiet.getMaxCarbohydrates());
        System.out.printf("- Максимум калорий: %.1f ккал%n%n", myDiet.getMaxCalories());

        System.out.println("Создаем продукты...");

        Product apple = new Product("Яблоко", 0.3, 0.2, 14.0);

        Product chickenBreast = new Product("Куриная грудка", 31.0, 3.6, 0.0, 165.0);

        Product oatmeal = new Product("Овсянка", 13.0, 6.0, 67.0);

        Product cottageCheese = new Product("Творог 5%", 16.0, 5.0, 3.0, 121.0);

        Product banana = new Product("Банан", 89.0);

        Product salmon = new Product("Лосось", 20.0, 13.0, 0.0, 208.0);

        Product chocolateTemplate = new Product("Шоколад молочный", 6.0, 35.0, 55.0, 550.0);
        Product chocolate = new Product(chocolateTemplate);

        Product carrot = new Product("Морковь", 0.9, 0.2, 9.6);

        System.out.println("Продукты созданы успешно!\n");

        System.out.println("=== ПОПЫТКА ДОБАВЛЕНИЯ ПРОДУКТОВ ===");
        myDiet.addProduct(apple);
        myDiet.addProduct(chickenBreast);
        myDiet.addProduct(oatmeal);
        myDiet.addProduct(cottageCheese);
        myDiet.addProduct(banana);
        myDiet.addProduct(salmon);
        myDiet.addProduct(chocolate);
        myDiet.addProduct(carrot);

        System.out.println("\n=== РЕЗУЛЬТАТЫ ===");

        myDiet.printAllProductNames();

        System.out.printf("%nИтого добавлено продуктов: %d%n", myDiet.getProductCount());

        System.out.println("\n=== ПОЛНАЯ ИНФОРМАЦИЯ О ДОБАВЛЕННЫХ ПРОДУКТАХ ===");

        myDiet.printAllProducts();

        System.out.println("\n=== ПРОГРАММА ЗАВЕРШЕНА ===");
    }
}