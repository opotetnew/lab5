package Lab5OOP;

/**
 * Demonstrates operations with sweets in a children's gift.
 *
 * @author Potetniev Oleksandr
 */
public class Main {
    /**
     * Creates a demonstration entry point object.
     */
    public Main() {
    }

    /**
     * Runs the fifth laboratory work demonstration.
     *
     * @param args command-line arguments that are not used
     */
    public static void main(String[] args) {
        try {
            Sweet[] sweets = {
                    new ChocolateCandy("Milky Star", "Roshen", 36.5, 28.50, 62.0, "milk cream"),
                    new CaramelCandy("Golden Drop", "Konti", 18.0, 9.40, 0.0, true),
                    new JellyCandy("Berry Bears", "Sweeto", 42.0, 24.70, 5.0, "bears"),
                    new ChocolateCandy("Dark Wave", "Millennium", 31.0, 32.80, 78.0, "nuts"),
                    new CaramelCandy("Mint Spark", "AVK", 15.5, 8.90, 0.0, false),
                    new JellyCandy("Fruit Cubes", "Sweeto", 38.5, 22.30, 8.0, "cubes"),
                    new ChocolateCandy("Nut Crown", "Roshen", 44.0, 36.20, 55.0, "hazelnut")
            };

            ChildGift gift = new ChildGift(sweets);

            System.out.println("Початковий склад дитячого подарунка:");
            gift.printSweets();

            System.out.println();
            System.out.printf("Загальна вага подарунка: %.1f г%n", gift.calculateTotalWeight());

            gift.sortByWeightAscending();

            System.out.println();
            System.out.println("Солодощі після сортування за вагою за зростанням:");
            gift.printSweets();

            double minChocolatePercent = 50.0;
            double maxChocolatePercent = 80.0;
            Sweet[] foundSweets = gift.findByChocolatePercentRange(minChocolatePercent, maxChocolatePercent);

            System.out.println();
            System.out.printf(
                    "Солодощі з вмістом шоколаду від %.1f%% до %.1f%%%n",
                    minChocolatePercent,
                    maxChocolatePercent
            );
            ChildGift.printSweets(foundSweets);
        } catch (IllegalArgumentException exception) {
            System.err.println("Некоректні дані: " + exception.getMessage());
        } catch (Exception exception) {
            System.err.println("Помилка виконання програми: " + exception.getMessage());
        }
    }
}
