package Lab5OOP;

/**
 * Represents jelly candy with a defined shape.
 *
 * @author Potetniev Oleksandr
 */
public class JellyCandy extends Sweet {
    private final String shape;

    /**
     * Creates a jelly candy object.
     *
     * @param name candy name
     * @param producer candy producer
     * @param weightGram candy weight in grams
     * @param priceUah candy price in Ukrainian hryvnias
     * @param chocolatePercent chocolate content percentage
     * @param shape candy shape
     * @throws IllegalArgumentException if {@code shape} is blank
     */
    public JellyCandy(String name, String producer, double weightGram,
                      double priceUah, double chocolatePercent, String shape) {
        super(name, producer, weightGram, priceUah, chocolatePercent);

        if (shape == null || shape.trim().isEmpty()) {
            throw new IllegalArgumentException("Форма желейної цукерки не може бути порожньою.");
        }

        this.shape = shape;
    }

    /**
     * Gets the candy shape.
     *
     * @return candy shape
     */
    public String getShape() {
        return shape;
    }

    @Override
    /**
     * Gets the type name of this sweet.
     *
     * @return sweet type name
     */
    public String getSweetType() {
        return "Jelly";
    }
}
