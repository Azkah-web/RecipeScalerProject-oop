package recipescaler;

public class DrinkRecipe extends Recipe {
    private boolean servedHot;

    public DrinkRecipe(String name, int baseServings, boolean servedHot) {
        super(name, baseServings);
        this.servedHot = servedHot;
    }

    public boolean isServedHot() {
        return servedHot;
    }

    @Override
    public void displayScaledRecipe(int targetServings) {
        super.displayScaledRecipe(targetServings);
        String style = servedHot ? "Hot / Simmered" : "Chilled / Iced";
        System.out.println("Serving Style: " + style);
    }
}