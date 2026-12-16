package recipescaler;

public class BakingRecipe extends Recipe {
    private int ovenTempCelsius;

    public BakingRecipe(String name, int baseServings, int ovenTempCelsius) {
        super(name, baseServings);
        this.ovenTempCelsius = ovenTempCelsius;
    }

    public int getOvenTempCelsius() {
        return ovenTempCelsius;
    }

    @Override
    public void displayScaledRecipe(int targetServings) {
        super.displayScaledRecipe(targetServings);
        System.out.println("Baking Note: Preheat oven to " + ovenTempCelsius + " C.");
    }
}