package Lab4OOP;

/**
 * Demonstrates parsing text into objects and removing repeated first letters.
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
     * Runs the fourth laboratory work demonstration.
     *
     * @param args command-line arguments that are not used
     */
    public static void main(String[] args) {
        try {
            StringBuffer sourceText = new StringBuffer(
                    "Tonight\t   the city feels alive, and every streetlight shines through the rain. "
                            + "People hurry   past small cafes, talking about dreams, music, and tomorrow. "
                            + "Some moments\tseem simple, but sometimes simple moments stay in memory forever."
            );

            TextProcessor processor = new TextProcessor();
            Text text = processor.parse(sourceText);
            Text processedText = processor.removeRepeatedFirstLetters(text);

            System.out.println("Початковий текст:");
            System.out.println(sourceText);
            System.out.println();

            System.out.println("Текст після розбору на об'єкти та нормалізації пробілів:");
            System.out.println(text);
            System.out.println();

            System.out.println("Оброблений текст:");
            System.out.println(processedText);
        } catch (IllegalArgumentException exception) {
            System.err.println("Некоректні дані: " + exception.getMessage());
        } catch (Exception exception) {
            System.err.println("Помилка виконання програми: " + exception.getMessage());
        }
    }
}
