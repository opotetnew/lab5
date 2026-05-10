package Lab4OOP;

/**
 * Represents a punctuation mark in a sentence.
 *
 * @author Potetniev Oleksandr
 */
public class PunctuationMark {
    private final char value;

    /**
     * Creates a punctuation mark from the specified character.
     *
     * @param value punctuation character
     * @throws IllegalArgumentException if {@code value} is a letter or
     *                                  whitespace character
     */
    public PunctuationMark(char value) {
        if (Character.isLetter(value) || Character.isWhitespace(value)) {
            throw new IllegalArgumentException("Символ не є розділовим знаком.");
        }

        this.value = value;
    }

    /**
     * Checks whether this punctuation mark ends a sentence.
     *
     * @return {@code true} if this mark finishes a sentence
     */
    public boolean endsSentence() {
        return value == '.' || value == '!' || value == '?';
    }

    /**
     * Checks whether this punctuation mark requires a following space.
     *
     * @return {@code true} if this mark should be followed by a space
     */
    public boolean needsSpaceAfter() {
        return value == ',' || value == ';' || value == ':';
    }

    @Override
    public String toString() {
        return Character.toString(value);
    }
}
