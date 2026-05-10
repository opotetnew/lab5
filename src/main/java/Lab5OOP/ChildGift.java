package Lab5OOP;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Represents a children's gift composed of sweet products.
 *
 * @author Potetniev Oleksandr
 */
public class ChildGift {
    private final Sweet[] sweets;

    /**
     * Creates a gift from an array of sweets.
     *
     * @param sweets sweets included in the gift
     * @throws IllegalArgumentException if the array is empty, {@code null}, or
     *                                  contains {@code null}
     */
    public ChildGift(Sweet[] sweets) {
        if (sweets == null || sweets.length == 0) {
            throw new IllegalArgumentException("Подарунок повинен містити хоча б один солодкий виріб.");
        }

        for (Sweet sweet : sweets) {
            if (sweet == null) {
                throw new IllegalArgumentException("Подарунок не може містити null-елементи.");
            }
        }

        this.sweets = Arrays.copyOf(sweets, sweets.length);
    }

    /**
     * Calculates the total weight of all sweets in the gift.
     *
     * @return total weight in grams
     */
    public double calculateTotalWeight() {
        double totalWeight = 0;

        for (Sweet sweet : sweets) {
            totalWeight += sweet.getWeightGram();
        }

        return totalWeight;
    }

    /**
     * Sorts sweets in the gift by weight in ascending order.
     */
    public void sortByWeightAscending() {
        Arrays.sort(sweets, Comparator.comparingDouble(Sweet::getWeightGram));
    }

    /**
     * Finds sweets with chocolate content inside the specified inclusive range.
     *
     * @param minPercent minimum chocolate percentage
     * @param maxPercent maximum chocolate percentage
     * @return matching sweets
     * @throws IllegalArgumentException if the range is outside 0..100 or
     *                                  minimum is greater than maximum
     */
    public Sweet[] findByChocolatePercentRange(double minPercent, double maxPercent) {
        if (minPercent < 0 || maxPercent > 100 || minPercent > maxPercent) {
            throw new IllegalArgumentException("Діапазон вмісту шоколаду задано некоректно.");
        }

        Sweet[] temporaryResult = new Sweet[sweets.length];
        int resultLength = 0;

        for (Sweet sweet : sweets) {
            if (sweet.getChocolatePercent() >= minPercent && sweet.getChocolatePercent() <= maxPercent) {
                temporaryResult[resultLength] = sweet;
                resultLength++;
            }
        }

        return Arrays.copyOf(temporaryResult, resultLength);
    }

    /**
     * Prints all sweets in this gift as a formatted table.
     */
    public void printSweets() {
        System.out.printf(
                "%-18s %-14s %-14s %10s %12s %10s%n",
                "Тип", "Назва", "Виробник", "Вага", "Ціна", "Шоколад"
        );

        for (Sweet sweet : sweets) {
            System.out.println(sweet);
        }
    }

    /**
     * Prints the provided sweets as a formatted table.
     *
     * @param sweets sweets to print
     * @throws IllegalArgumentException if {@code sweets} is {@code null}
     */
    public static void printSweets(Sweet[] sweets) {
        if (sweets == null) {
            throw new IllegalArgumentException("Масив солодощів не може бути null.");
        }

        if (sweets.length == 0) {
            System.out.println("Солодощів за заданим діапазоном не знайдено.");
            return;
        }

        System.out.printf(
                "%-18s %-14s %-14s %10s %12s %10s%n",
                "Тип", "Назва", "Виробник", "Вага", "Ціна", "Шоколад"
        );

        for (Sweet sweet : sweets) {
            System.out.println(sweet);
        }
    }
}
