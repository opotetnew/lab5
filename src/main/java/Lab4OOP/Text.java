package Lab4OOP;

import java.util.Arrays;

/**
 * Represents a full text as an array of sentences.
 *
 * @author Potetniev Oleksandr
 */
public class Text {
    private final Sentence[] sentences;

    /**
     * Creates text from validated sentences.
     *
     * @param sentences source sentences
     * @throws IllegalArgumentException if {@code sentences} is {@code null} or
     *                                  contains {@code null}
     */
    public Text(Sentence[] sentences) {
        if (sentences == null) {
            throw new IllegalArgumentException("Масив речень не може бути null.");
        }

        for (Sentence sentence : sentences) {
            if (sentence == null) {
                throw new IllegalArgumentException("Текст не може містити null-речення.");
            }
        }

        this.sentences = Arrays.copyOf(sentences, sentences.length);
    }

    /**
     * Gets the sentences of this text.
     *
     * @return defensive copy of text sentences
     */
    public Sentence[] getSentences() {
        return Arrays.copyOf(sentences, sentences.length);
    }

    /**
     * Removes repeated first letters from every word in every sentence.
     *
     * @return new processed text
     */
    public Text removeRepeatedFirstLetters() {
        Sentence[] processedSentences = new Sentence[sentences.length];

        for (int index = 0; index < sentences.length; index++) {
            processedSentences[index] = sentences[index].removeRepeatedFirstLetters();
        }

        return new Text(processedSentences);
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();

        for (int index = 0; index < sentences.length; index++) {
            if (index > 0) {
                builder.append(' ');
            }

            builder.append(sentences[index]);
        }

        return builder.toString();
    }
}
