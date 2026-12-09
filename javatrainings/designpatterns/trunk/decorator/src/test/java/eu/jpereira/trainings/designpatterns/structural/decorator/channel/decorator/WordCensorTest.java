package eu.jpereira.trainings.designpatterns.structural.decorator.channel.decorator;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;

import org.junit.Test;

import eu.jpereira.trainings.designpatterns.structural.decorator.channel.SocialChannel;
import eu.jpereira.trainings.designpatterns.structural.decorator.channel.SocialChannelBuilder;
import eu.jpereira.trainings.designpatterns.structural.decorator.channel.SocialChannelProperties;
import eu.jpereira.trainings.designpatterns.structural.decorator.channel.SocialChannelPropertyKey;
import eu.jpereira.trainings.designpatterns.structural.decorator.channel.spy.TestSpySocialChannel;

public class WordCensorTest extends AbstractSocialChanneldDecoratorTest {

    /**
     * Вспомогательный метод: оборачивает spy-канал в переданный цензор,
     * отправляет сообщение и возвращает то, что реально дошло до канала.
     */
    private String deliver(WordCensor censor, String message) {
        SocialChannelBuilder builder = createTestSpySocialChannelBuilder();
        SocialChannelProperties props = new SocialChannelProperties()
                .putProperty(SocialChannelPropertyKey.NAME, TestSpySocialChannel.NAME);

        SocialChannel channel = builder.with(censor).getDecoratedChannel(props);
        channel.deliverMessage(message);

        // spy-канал тот же, что был создан выше
        TestSpySocialChannel spyChannel = (TestSpySocialChannel) builder.buildChannel(props);
        return spyChannel.lastMessagePublished();
    }

    @Test
    public void testCensorWord() {
        // пример из задания (знаки "!!" остаются, цензор заменяет только слово)
        assertEquals("### Windows is great!!",
                deliver(new WordCensor("Microsoft"), "Microsoft Windows is great!!"));
    }

    @Test
    public void testMessageWithoutCensoredWordIsNotChanged() {
        assertEquals("Linux is great!!", deliver(new WordCensor("Microsoft"), "Linux is great!!"));
    }

    @Test
    public void testCensorIsCaseInsensitive() {
        assertEquals("### windows", deliver(new WordCensor("Microsoft"), "MICROSOFT windows"));
    }

    @Test
    public void testCensorSeveralWords() {
        WordCensor censor = new WordCensor(Arrays.asList("Microsoft", "Oracle"));
        assertEquals("### and ### are big", deliver(censor, "Microsoft and Oracle are big"));
    }

    @Test
    public void testCensorRepeatedWord() {
        assertEquals("###, ###!", deliver(new WordCensor("Microsoft"), "Microsoft, Microsoft!"));
    }

    @Test
    public void testCensorOnlyWholeWords() {
        // слово внутри другого слова не цензурируется
        assertEquals("Microsoftware is not ###",
                deliver(new WordCensor("Microsoft"), "Microsoftware is not Microsoft"));
    }

    @Test
    public void testWithoutBuilder() {
        // конструктор, в который канал передаётся сразу
        SocialChannel spy = new TestSpySocialChannel();
        SocialChannel channel = new WordCensor("Microsoft", spy);

        channel.deliverMessage("Microsoft Windows is great!!");

        assertEquals("### Windows is great!!", ((TestSpySocialChannel) spy).lastMessagePublished());
    }
}

//cd C:\l3.2\javatrainings\designpatterns\trunk\decorator
//mvn test -Dtest=WordCensorTest
//mvn test -Dtest=ChainCensorDecoratorTest
//mvn test
//mvn cobertura:cobertura