package eu.jpereira.trainings.designpatterns.structural.decorator.channel.decorator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

import eu.jpereira.trainings.designpatterns.structural.decorator.channel.SocialChannel;

/**
 * Декоратор, который заменяет запрещённые слова на "###"
 * перед передачей сообщения в декорируемый канал.
 */
public class WordCensor extends SocialChannelDecorator {

    // Чем заменяем запрещённое слово
    private static final String MASK = "###";

    private List<String> censoredWords;

    /**
     * Один запрещённый слово; канал будет подставлен билдером
     * (через setDecoratedSocialChannel), как у MessageTruncator и URLAppender.
     */
    public WordCensor(String censoredWord) {
        this(Collections.singletonList(censoredWord));
    }

    /** Одно слово и сразу декорируемый канал. */
    public WordCensor(String censoredWord, SocialChannel decoratedChannel) {
        this(Collections.singletonList(censoredWord), decoratedChannel);
    }

    /** Несколько запрещённых слов; канал подставит билдер. */
    public WordCensor(List<String> censoredWords) {
        this.censoredWords = new ArrayList<String>(censoredWords);
    }

    /** Несколько запрещённых слов и сразу декорируемый канал. */
    public WordCensor(List<String> censoredWords, SocialChannel decoratedChannel) {
        this(censoredWords);
        this.delegate = decoratedChannel;
    }

    @Override
    public void deliverMessage(String message) {
        // 1. меняем сообщение, 2. передаём дальше по цепочке
        delegate.deliverMessage(censor(message));
    }

    private String censor(String message) {
        String result = message;
        for (String word : censoredWords) {
            // (?i)      - без учёта регистра
            // \b        - граница слова: "Microsoftware" не будет затронуто
            // Pattern.quote - слово воспринимается как обычный текст, не как регулярка
            result = result.replaceAll("(?i)\\b" + Pattern.quote(word) + "\\b", MASK);
        }
        return result;
    }
}