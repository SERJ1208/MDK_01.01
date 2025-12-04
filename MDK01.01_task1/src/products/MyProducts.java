package products;

import java.util.ArrayList;
import java.util.List;

public class MyProducts {
    private double maxProteins;
    private double maxFats;
    private double maxCarbohydrates;
    private double maxCalories;
    private List<Product> productList;

    public MyProducts(double maxProteins, double maxFats, double maxCarbohydrates, double maxCalories) {
        setMaxProteins(maxProteins);
        setMaxFats(maxFats);
        setMaxCarbohydrates(maxCarbohydrates);
        setMaxCalories(maxCalories);
        this.productList = new ArrayList<>();
    }

    public double getMaxProteins() {
        return maxProteins;
    }

    public void setMaxProteins(double maxProteins) {
        if (maxProteins <= 0) {
            throw new IllegalArgumentException("Максимальное количество белков должно быть положительным");
        }
        this.maxProteins = maxProteins;
    }

    public double getMaxFats() {
        return maxFats;
    }

    public void setMaxFats(double maxFats) {
        if (maxFats <= 0) {
            throw new IllegalArgumentException("Максимальное количество жиров должно быть положительным");
        }
        this.maxFats = maxFats;
    }

    public double getMaxCarbohydrates() {
        return maxCarbohydrates;
    }

    public void setMaxCarbohydrates(double maxCarbohydrates) {
        if (maxCarbohydrates <= 0) {
            throw new IllegalArgumentException("Максимальное количество углеводов должно быть положительным");
        }
        this.maxCarbohydrates = maxCarbohydrates;
    }

    public double getMaxCalories() {
        return maxCalories;
    }

    public void setMaxCalories(double maxCalories) {
        if (maxCalories <= 0) {
            throw new IllegalArgumentException("Максимальное количество калорий должно быть положительным");
        }
        this.maxCalories = maxCalories;
    }

    public List<Product> getProductList() {
        return new ArrayList<>(productList); // возвращаем копию для защиты данных
    }

    public boolean addProduct(Product product) {
        if (product == null) {
            System.out.println("Ошибка: продукт не может быть null");
            return false;
        }

        StringBuilder errorMessage = new StringBuilder();

        if (product.getProteins() > maxProteins) {
            errorMessage.append(String.format("- слишком много белков (%.1f > %.1f)%n",
                    product.getProteins(), maxProteins));
        }

        if (product.getFats() > maxFats) {
            errorMessage.append(String.format("- слишком много жиров (%.1f > %.1f)%n",
                    product.getFats(), maxFats));
        }

        if (product.getCarbohydrates() > maxCarbohydrates) {
            errorMessage.append(String.format("- слишком много углеводов (%.1f > %.1f)%n",
                    product.getCarbohydrates(), maxCarbohydrates));
        }

        if (product.getCalories() > maxCalories) {
            errorMessage.append(String.format("- слишком много калорий (%.1f > %.1f)%n",
                    product.getCalories(), maxCalories));
        }

        if (errorMessage.length() > 0) {
            System.out.printf("Продукт '%s' не может быть добавлен по причинам:%n%s",
                    product.getName(), errorMessage.toString());
            return false;
        }

        productList.add(product);
        System.out.printf("Продукт '%s' успешно добавлен!%n", product.getName());
        return true;
    }

    public void printAllProductNames() {
        if (productList.isEmpty()) {
            System.out.println("Список продуктов пуст");
            return;
        }

        System.out.println("Список продуктов:");
        for (int i = 0; i < productList.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, productList.get(i).getName());
        }
    }

    public void printAllProducts() {
        if (productList.isEmpty()) {
            System.out.println("Список продуктов пуст");
            return;
        }

        System.out.println("Полная информация о продуктах:");
        for (Product product : productList) {
            System.out.println(product);
        }
    }

    public int getProductCount() {
        return productList.size();
    }
}