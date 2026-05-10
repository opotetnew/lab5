package Lab3OOP;

import java.util.Objects;

/**
 * Represents one cosmetic product in the catalog.
 *
 * @author Potetniev Oleksandr
 */
public class Cosmetic {
    private final String name;
    private final String brand;
    private final String category;
    private final int volumeMl;
    private final double priceUah;

    /**
     * Creates a cosmetic product with validated product data.
     *
     * @param name product name
     * @param brand product brand
     * @param category product category
     * @param volumeMl product volume in milliliters
     * @param priceUah product price in Ukrainian hryvnias
     * @throws IllegalArgumentException if any text field is blank or a numeric
     *                                  value is not positive
     */
    public Cosmetic(String name, String brand, String category, int volumeMl, double priceUah) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Назва косметичного засобу не може бути порожньою.");
        }

        if (brand == null || brand.trim().isEmpty()) {
            throw new IllegalArgumentException("Бренд косметичного засобу не може бути порожнім.");
        }

        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Категорія косметичного засобу не може бути порожньою.");
        }

        if (volumeMl <= 0) {
            throw new IllegalArgumentException("Об'єм косметичного засобу має бути більшим за нуль.");
        }

        if (priceUah <= 0) {
            throw new IllegalArgumentException("Ціна косметичного засобу має бути більшою за нуль.");
        }

        this.name = name;
        this.brand = brand;
        this.category = category;
        this.volumeMl = volumeMl;
        this.priceUah = priceUah;
    }

    /**
     * Gets the product name.
     *
     * @return product name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the product brand.
     *
     * @return product brand
     */
    public String getBrand() {
        return brand;
    }

    /**
     * Gets the product category.
     *
     * @return product category
     */
    public String getCategory() {
        return category;
    }

    /**
     * Gets the product volume.
     *
     * @return product volume in milliliters
     */
    public int getVolumeMl() {
        return volumeMl;
    }

    /**
     * Gets the product price.
     *
     * @return product price in Ukrainian hryvnias
     */
    public double getPriceUah() {
        return priceUah;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof Cosmetic)) {
            return false;
        }

        Cosmetic cosmetic = (Cosmetic) object;

        return volumeMl == cosmetic.volumeMl
                && Double.compare(priceUah, cosmetic.priceUah) == 0
                && name.equals(cosmetic.name)
                && brand.equals(cosmetic.brand)
                && category.equals(cosmetic.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, brand, category, volumeMl, priceUah);
    }

    @Override
    public String toString() {
        return String.format(
                "%-18s %-14s %-14s %5d мл %8.2f грн",
                name, brand, category, volumeMl, priceUah
        );
    }
}
