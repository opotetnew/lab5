package Lab3OOP;


/**
 * Demonstrates cosmetic catalog sorting and identical object search.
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
     * Runs the third laboratory work demonstration.
     *
     * @param args command-line arguments that are not used
     */
    public static void main(String[] args) {
        try {
            Cosmetic[] cosmetics = {
                    new Cosmetic("Hydra Cream", "Lumera", "Cream", 50, 420.00),
                    new Cosmetic("Soft Cleanser", "Avenor", "Cleanser", 150, 310.50),
                    new Cosmetic("Night Serum", "DermaPlus", "Serum", 30, 620.00),
                    new Cosmetic("Fresh Toner", "Lumera", "Toner", 200, 310.50),
                    new Cosmetic("Repair Mask", "MiraCare", "Mask", 100, 455.90),
                    new Cosmetic("Daily Lotion", "Avenor", "Lotion", 250, 420.00)
            };

            CosmeticCatalog catalog = new CosmeticCatalog();

            System.out.println("Початковий масив косметичних засобів:");
            catalog.printCosmetics(cosmetics);

            catalog.sortByPriceAscendingAndVolumeDescending(cosmetics);

            System.out.println();
            System.out.println("Масив після сортування за ціною за зростанням");
            System.out.println("та за об'ємом за спаданням при однаковій ціні:");
            catalog.printCosmetics(cosmetics);

            Cosmetic targetCosmetic = new Cosmetic("Fresh Toner", "Lumera", "Toner", 200, 310.50);
            Cosmetic foundCosmetic = catalog.findIdentical(cosmetics, targetCosmetic);

            System.out.println();
            System.out.println("Об'єкт для пошуку:");
            System.out.println(targetCosmetic);

            System.out.println();
            if (foundCosmetic != null) {
                System.out.println("Ідентичний об'єкт знайдено:");
                System.out.println(foundCosmetic);
            } else {
                System.out.println("Ідентичний об'єкт не знайдено.");
            }
        } catch (IllegalArgumentException exception) {
            System.err.println("Некоректні дані: " + exception.getMessage());
        } catch (Exception exception) {
            System.err.println("Помилка виконання програми: " + exception.getMessage());
        }
    }
}
