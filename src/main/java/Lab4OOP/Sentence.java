package Lab4OOP;

import java.util.Arrays;

/**
 * Represents a sentence composed of words and punctuation marks.
 *
 * @author Potetniev Oleksandr
 */
public class Sentence {
    private final Object[] elements;

    /**
     * Creates a sentence from words and punctuation marks.
     *
     * @param elements sentence elements
     * @throws IllegalArgumentException if the array is empty, {@code null}, or
     *                                  contains unsupported elements
     */
    public Sentence(Object[] elements) {
        if (elements == null || elements.length == 0) {
            throw new IllegalArgumentException("Речення повинно містити елементи.");
        }

        for (Object element : elements) {
            if (!(element instanceof Word) && !(element instanceof PunctuationMark)) {
                throw new IllegalArgumentException("Речення може містити тільки слова та розділові знаки.");
            }
        }

        this.elements = Arrays.copyOf(elements, elements.length);
    }

    /**
     * Gets the elements of this sentence.
     *
     * @return defensive copy of sentence elements
     */
    public Object[] getElements() {
        return Arrays.copyOf(elements, elements.length);
    }

    /**
     * Removes repeated first letters from every word in this sentence.
     *
     * @return new sentence with processed words
     */
    public Sentence removeRepeatedFirstLetters() {
        Object[] processedElements = new Object[elements.length];

        for (int index = 0; index < elements.length; index++) {
            if (elements[index] instanceof Word) {
                processedElements[index] = ((Word) elements[index]).removeRepeatedFirstLetter();
            } else {
                processedElements[index] = elements[index];
            }
        }

        return new Sentence(processedElements);
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        Object previousElement = null;

        for (Object element : elements) {
            if (element instanceof Word) {
                if (builder.length() > 0 && previousElement instanceof Word) {
                    builder.append(' ');
                }

                if (builder.length() > 0
                        && previousElement instanceof PunctuationMark
                        && ((PunctuationMark) previousElement).needsSpaceAfter()) {
                    builder.append(' ');
                }

                builder.append(element);
            } else {
                builder.append(element);
            }

            previousElement = element;
        }

        return builder.toString();
    }
}
