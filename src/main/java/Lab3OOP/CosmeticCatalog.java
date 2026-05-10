package Lab3OOP;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Provides operations for sorting, searching, and printing cosmetics.
 *
 * @author Potetniev Oleksandr
 */
public class CosmeticCatalog {
    /**
     * Creates a catalog service for cosmetic operations.
     */
    public CosmeticCatalog() {
    }

    /**
     * Sorts cosmetics by price in ascending order and by volume in descending
     * order when prices are equal.
     *
     * @param cosmetics array of cosmetics to sort
     * @throws IllegalArgumentException if {@code cosmetics} is {@code null}
     */
    public void sortByPriceAscendingAndVolumeDescending(Cosmetic[] cosmetics) {
        if (cosmetics == null) {
            throw new IllegalArgumentException("Масив косметичних засобів не може бути null.");
        }

        Arrays.sort(
                cosmetics,
                Comparator.comparingDouble(Cosmetic::getPriceUah)
                        .thenComparing(Comparator.comparingInt(Cosmetic::getVolumeMl).reversed())
        );
    }

    /**
     * Finds an object that is equal to the target cosmetic.
     *
     * @param cosmetics array to search in
     * @param target cosmetic object to find
     * @return matching cosmetic or {@code null} if no match exists
     * @throws IllegalArgumentException if {@code cosmetics} or {@code target}
     *                                  is {@code null}
     */
    public Cosmetic findIdentical(Cosmetic[] cosmetics, Cosmetic target) {
        if (cosmetics == null) {
            throw new IllegalArgumentException("Масив косметичних засобів не може бути null.");
        }

        if (target == null) {
            throw new IllegalArgumentException("Об'єкт для пошуку не може бути null.");
        }

        for (Cosmetic cosmetic : cosmetics) {
            if (target.equals(cosmetic)) {
                return cosmetic;
            }
        }

        return null;
    }

    /**
     * Prints cosmetic products as a formatted table.
     *
     * @param cosmetics array of cosmetics to print
     * @throws IllegalArgumentException if {@code cosmetics} is {@code null}
     */
    public void printCosmetics(Cosmetic[] cosmetics) {
        if (cosmetics == null) {
            throw new IllegalArgumentException("Масив косметичних засобів не може бути null.");
        }

        System.out.printf(
                "%-18s %-14s %-14s %8s %12s%n",
                "Назва", "Бренд", "Категорія", "Об'єм", "Ціна"
        );

        for (Cosmetic cosmetic : cosmetics) {
            System.out.println(cosmetic);
        }
    }
}
