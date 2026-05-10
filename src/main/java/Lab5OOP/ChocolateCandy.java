package Lab5OOP;

/**
 * Represents chocolate candy with a filling.
 *
 * @author Potetniev Oleksandr
 */
public class ChocolateCandy extends Sweet {
    private final String filling;

    /**
     * Creates a chocolate candy object.
     *
     * @param name candy name
     * @param producer candy producer
     * @param weightGram candy weight in grams
     * @param priceUah candy price in Ukrainian hryvnias
     * @param chocolatePercent chocolate content percentage
     * @param filling candy filling
     * @throws IllegalArgumentException if {@code filling} is blank
     */
    public ChocolateCandy(String name, String producer, double weightGram,
                          double priceUah, double chocolatePercent, String filling) {
        super(name, producer, weightGram, priceUah, chocolatePercent);

        if (filling == null || filling.trim().isEmpty()) {
            throw new IllegalArgumentException("Начинка шоколадної цукерки не може бути порожньою.");
        }

        this.filling = filling;
    }

    /**
     * Gets the candy filling.
     *
     * @return candy filling
     */
    public String getFilling() {
        return filling;
    }

    @Override
    /**
     * Gets the type name of this sweet.
     *
     * @return sweet type name
     */
    public String getSweetType() {
        return "Chocolate";
    }
}
