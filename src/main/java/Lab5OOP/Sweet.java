package Lab5OOP;

import java.util.Objects;

/**
 * Base class for sweet products used in a children's gift.
 *
 * @author Potetniev Oleksandr
 */
public abstract class Sweet {
    private final String name;
    private final String producer;
    private final double weightGram;
    private final double priceUah;
    private final double chocolatePercent;

    /**
     * Creates a sweet product with common validated fields.
     *
     * @param name sweet name
     * @param producer sweet producer
     * @param weightGram sweet weight in grams
     * @param priceUah sweet price in Ukrainian hryvnias
     * @param chocolatePercent chocolate content percentage
     * @throws IllegalArgumentException if text fields are blank, numeric values
     *                                  are not positive, or chocolate content
     *                                  is outside the 0..100 range
     */
    public Sweet(String name, String producer, double weightGram, double priceUah, double chocolatePercent) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Назва солодощів не може бути порожньою.");
        }

        if (producer == null || producer.trim().isEmpty()) {
            throw new IllegalArgumentException("Виробник солодощів не може бути порожнім.");
        }

        if (weightGram <= 0) {
            throw new IllegalArgumentException("Вага солодощів має бути більшою за нуль.");
        }

        if (priceUah <= 0) {
            throw new IllegalArgumentException("Ціна солодощів має бути більшою за нуль.");
        }

        if (chocolatePercent < 0 || chocolatePercent > 100) {
            throw new IllegalArgumentException("Вміст шоколаду має бути в межах від 0 до 100.");
        }

        this.name = name;
        this.producer = producer;
        this.weightGram = weightGram;
        this.priceUah = priceUah;
        this.chocolatePercent = chocolatePercent;
    }

    /**
     * Gets the sweet name.
     *
     * @return sweet name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the sweet producer.
     *
     * @return sweet producer
     */
    public String getProducer() {
        return producer;
    }

    /**
     * Gets the sweet weight.
     *
     * @return sweet weight in grams
     */
    public double getWeightGram() {
        return weightGram;
    }

    /**
     * Gets the sweet price.
     *
     * @return sweet price in Ukrainian hryvnias
     */
    public double getPriceUah() {
        return priceUah;
    }

    /**
     * Gets the chocolate content percentage.
     *
     * @return chocolate content percentage
     */
    public double getChocolatePercent() {
        return chocolatePercent;
    }

    /**
     * Gets the concrete sweet type name.
     *
     * @return concrete sweet type name
     */
    public abstract String getSweetType();

    @Override
    public String toString() {
        return String.format(
                "%-18s %-14s %-14s %8.1f г %8.2f грн %8.1f%%",
                getSweetType(), name, producer, weightGram, priceUah, chocolatePercent
        );
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof Sweet)) {
            return false;
        }

        Sweet sweet = (Sweet) object;

        return Double.compare(weightGram, sweet.weightGram) == 0
                && Double.compare(priceUah, sweet.priceUah) == 0
                && Double.compare(chocolatePercent, sweet.chocolatePercent) == 0
                && name.equals(sweet.name)
                && producer.equals(sweet.producer)
                && getSweetType().equals(sweet.getSweetType());
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, producer, weightGram, priceUah, chocolatePercent, getSweetType());
    }
}
