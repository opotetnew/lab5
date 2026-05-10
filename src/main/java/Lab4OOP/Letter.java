package Lab4OOP;

/**
 * Represents a single letter as a text component.
 *
 * @author Potetniev Oleksandr
 */
public class Letter {
    private final char value;

    /**
     * Creates a letter from the specified character.
     *
     * @param value character value of the letter
     * @throws IllegalArgumentException if {@code value} is not a letter
     */
    public Letter(char value) {
        if (!Character.isLetter(value)) {
            throw new IllegalArgumentException("Символ має бути літерою.");
        }

        this.value = value;
    }

    /**
     * Gets the stored character.
     *
     * @return stored letter character
     */
    public char getValue() {
        return value;
    }

    /**
     * Compares this letter with another letter ignoring case.
     *
     * @param other letter to compare with
     * @return {@code true} if letters are equal ignoring case
     * @throws IllegalArgumentException if {@code other} is {@code null}
     */
    public boolean isSameLetter(Letter other) {
        if (other == null) {
            throw new IllegalArgumentException("Літера для порівняння не може бути null.");
        }

        return Character.toLowerCase(value) == Character.toLowerCase(other.value);
    }

    @Override
    public String toString() {
        return Character.toString(value);
    }
}
