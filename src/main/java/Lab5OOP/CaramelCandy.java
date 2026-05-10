package Lab5OOP;

/**
 * Represents caramel candy with an optional fruit taste.
 *
 * @author Potetniev Oleksandr
 */
public class CaramelCandy extends Sweet {
    private final boolean hasFruitTaste;

    /**
     * Creates a caramel candy object.
     *
     * @param name candy name
     * @param producer candy producer
     * @param weightGram candy weight in grams
     * @param priceUah candy price in Ukrainian hryvnias
     * @param chocolatePercent chocolate content percentage
     * @param hasFruitTaste whether the candy has a fruit taste
     */
    public CaramelCandy(String name, String producer, double weightGram,
                        double priceUah, double chocolatePercent, boolean hasFruitTaste) {
        super(name, producer, weightGram, priceUah, chocolatePercent);
        this.hasFruitTaste = hasFruitTaste;
    }

    /**
     * Checks whether the caramel has a fruit taste.
     *
     * @return {@code true} if the caramel has a fruit taste
     */
    public boolean hasFruitTaste() {
        return hasFruitTaste;
    }

    @Override
    /**
     * Gets the type name of this sweet.
     *
     * @return sweet type name
     */
    public String getSweetType() {
        return "Caramel";
    }
}
