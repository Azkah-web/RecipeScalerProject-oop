package recipescaler;

public class Ingredient {
    private String name;
    private String unit;
    private double quantityPerServing;

    public Ingredient(String name, String unit, double quantityPerServing) {
        this.name = name;
        this.unit = unit;
        this.quantityPerServing = quantityPerServing;
    }

    public String getName() {
        return name;
    }

    public String getUnit() {
        return unit;
    }

    public double getQuantityPerServing() {
        return quantityPerServing;
    }

    public double getScaledQuantity(int servings) {
        return quantityPerServing * servings;
    }
}