package eu.jpereira.trainings.designpatterns.structural.decorator.channel.decorator;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import eu.jpereira.trainings.designpatterns.structural.decorator.channel.SocialChannel;
import eu.jpereira.trainings.designpatterns.structural.decorator.channel.SocialChannelBuilder;
import eu.jpereira.trainings.designpatterns.structural.decorator.channel.SocialChannelProperties;
import eu.jpereira.trainings.designpatterns.structural.decorator.channel.SocialChannelPropertyKey;
import eu.jpereira.trainings.designpatterns.structural.decorator.channel.spy.TestSpySocialChannel;

public class ChainCensorDecoratorTest extends AbstractSocialChanneldDecoratorTest {

    private SocialChannelProperties createProps() {
        return new SocialChannelProperties()
                .putProperty(SocialChannelPropertyKey.NAME, TestSpySocialChannel.NAME);
    }

    @Test
    public void testCensorThenTruncate() {
        SocialChannelBuilder builder = createTestSpySocialChannelBuilder();
        SocialChannelProperties props = createProps();

        // сначала цензура ("### Windows is great!!", 22 символа), затем обрезка до 20
        SocialChannel channel = builder
                .with(new WordCensor("Microsoft"))
                .with(new MessageTruncator(20))
                .getDecoratedChannel(props);

        channel.deliverMessage("Microsoft Windows is great!!");

        TestSpySocialChannel spy = (TestSpySocialChannel) builder.buildChannel(props);
        assertEquals("### Windows is gr...", spy.lastMessagePublished());
    }

    @Test
    public void testCensorThenAppendUrl() {
        SocialChannelBuilder builder = createTestSpySocialChannelBuilder();
        SocialChannelProperties props = createProps();

        SocialChannel channel = builder
                .with(new WordCensor("Microsoft"))
                .with(new URLAppender("http://jpereira.eu"))
                .getDecoratedChannel(props);

        channel.deliverMessage("Microsoft Windows is great!!");

        TestSpySocialChannel spy = (TestSpySocialChannel) builder.buildChannel(props);
        assertEquals("### Windows is great!! http://jpereira.eu", spy.lastMessagePublished());
    }

    @Test
    public void testChainAllThreeDecorators() {
        SocialChannelBuilder builder = createTestSpySocialChannelBuilder();
        SocialChannelProperties props = createProps();

        SocialChannel channel = builder
                .with(new WordCensor("Microsoft"))
                .with(new MessageTruncator(20))
                .with(new URLAppender("http://jpereira.eu"))
                .getDecoratedChannel(props);

        channel.deliverMessage("Microsoft Windows is great!!");

        TestSpySocialChannel spy = (TestSpySocialChannel) builder.buildChannel(props);
        assertEquals("### Windows is gr... http://jpereira.eu", spy.lastMessagePublished());
    }

    @Test
    public void testOrderMatters() {
        SocialChannelBuilder builder = createTestSpySocialChannelBuilder();
        SocialChannelProperties props = createProps();

        // Сначала обрезка: "Microsoft Windows..." -> "Microso..."
        // Обрезанное слово уже не совпадает с "Microsoft", и цензор его пропускает
        SocialChannel channel = builder
                .with(new MessageTruncator(10))
                .with(new WordCensor("Microsoft"))
                .getDecoratedChannel(props);

        channel.deliverMessage("Microsoft Windows is great!!");

        TestSpySocialChannel spy = (TestSpySocialChannel) builder.buildChannel(props);
        assertEquals("Microso...", spy.lastMessagePublished());
    }

    @Test
    public void testChainWithoutBuilder() {
        SocialChannel spy = new TestSpySocialChannel();
        SocialChannel urlAppender = new URLAppender("http://jpereira.eu", spy);
        SocialChannel truncator = new MessageTruncator(20, urlAppender);
        SocialChannel censor = new WordCensor("Microsoft", truncator);

        censor.deliverMessage("Microsoft Windows is great!!");

        assertEquals("### Windows is gr... http://jpereira.eu",
                ((TestSpySocialChannel) spy).lastMessagePublished());
    }
}