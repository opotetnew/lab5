package Lab4OOP;

import java.util.Arrays;

/**
 * Represents a word as an ordered collection of letters.
 *
 * @author Potetniev Oleksandr
 */
public class Word {
    private final Letter[] letters;

    /**
     * Creates a word from letters.
     *
     * @param letters letters that form the word
     * @throws IllegalArgumentException if the array is empty, {@code null}, or
     *                                  contains {@code null}
     */
    public Word(Letter[] letters) {
        if (letters == null || letters.length == 0) {
            throw new IllegalArgumentException("Слово повинно містити хоча б одну літеру.");
        }

        for (Letter letter : letters) {
            if (letter == null) {
                throw new IllegalArgumentException("Слово не може містити null-літери.");
            }
        }

        this.letters = Arrays.copyOf(letters, letters.length);
    }

    /**
     * Creates a word from a string value.
     *
     * @param value source string
     * @return word built from the source string
     * @throws IllegalArgumentException if {@code value} is {@code null} or empty
     */
    public static Word fromString(String value) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("Рядок для створення слова не може бути порожнім.");
        }

        Letter[] wordLetters = new Letter[value.length()];

        for (int index = 0; index < value.length(); index++) {
            wordLetters[index] = new Letter(value.charAt(index));
        }

        return new Word(wordLetters);
    }

    /**
     * Removes letters equal to the first letter from the rest of the word.
     *
     * @return new word with repeated first letters removed
     */
    public Word removeRepeatedFirstLetter() {
        Letter firstLetter = letters[0];
        Letter[] temporaryLetters = new Letter[letters.length];
        temporaryLetters[0] = firstLetter;

        int resultLength = 1;

        for (int index = 1; index < letters.length; index++) {
            if (!letters[index].isSameLetter(firstLetter)) {
                temporaryLetters[resultLength] = letters[index];
                resultLength++;
            }
        }

        return new Word(Arrays.copyOf(temporaryLetters, resultLength));
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();

        for (Letter letter : letters) {
            builder.append(letter);
        }

        return builder.toString();
    }
}
