package Lab4OOP;

import java.util.ArrayList;
import java.util.List;

/**
 * Parses source text and applies text transformations.
 *
 * @author Potetniev Oleksandr
 */
public class TextProcessor {
    /**
     * Creates a processor for parsing and transforming text.
     */
    public TextProcessor() {
    }

    /**
     * Parses a source buffer into a {@link Text} object.
     *
     * @param source source text buffer
     * @return parsed text object
     * @throws IllegalArgumentException if {@code source} is {@code null}
     */
    public Text parse(StringBuffer source) {
        if (source == null) {
            throw new IllegalArgumentException("Початковий текст не може бути null.");
        }

        List<Sentence> sentences = new ArrayList<>();
        List<Object> sentenceElements = new ArrayList<>();

        int index = 0;

        while (index < source.length()) {
            char currentCharacter = source.charAt(index);

            if (Character.isWhitespace(currentCharacter)) {
                index++;
                continue;
            }

            if (Character.isLetter(currentCharacter)) {
                StringBuilder wordBuilder = new StringBuilder();

                while (index < source.length() && Character.isLetter(source.charAt(index))) {
                    wordBuilder.append(source.charAt(index));
                    index++;
                }

                sentenceElements.add(Word.fromString(wordBuilder.toString()));
                continue;
            }

            PunctuationMark punctuationMark = new PunctuationMark(currentCharacter);
            sentenceElements.add(punctuationMark);
            index++;

            if (punctuationMark.endsSentence()) {
                sentences.add(new Sentence(sentenceElements.toArray()));
                sentenceElements.clear();
            }
        }

        if (!sentenceElements.isEmpty()) {
            sentences.add(new Sentence(sentenceElements.toArray()));
        }

        return new Text(sentences.toArray(new Sentence[0]));
    }

    /**
     * Removes repeated first letters from words in the given text.
     *
     * @param text text to process
     * @return processed text
     * @throws IllegalArgumentException if {@code text} is {@code null}
     */
    public Text removeRepeatedFirstLetters(Text text) {
        if (text == null) {
            throw new IllegalArgumentException("Текст для обробки не може бути null.");
        }

        return text.removeRepeatedFirstLetters();
    }
}
