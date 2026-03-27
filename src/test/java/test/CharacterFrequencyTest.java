package test;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CharacterFrequencyTest {

	@Test
    public void testBasicInput() {
        Map<Character, Integer> result = CharacterFrequency.countCharacters("hello");
        Assert.assertEquals(result.get('h'), Integer.valueOf(1));
        Assert.assertEquals(result.get('l'), Integer.valueOf(2));
    }

    @Test
    public void testEmptyInput() {
        Map<Character, Integer> result = CharacterFrequency.countCharacters("");
        Assert.assertTrue(result.isEmpty());
    }

    @Test
    public void testSpecialCharacters() {
        Map<Character, Integer> result = CharacterFrequency.countCharacters("a!a!");
        Assert.assertEquals(result.get('a'), Integer.valueOf(2));
        Assert.assertEquals(result.get('!'), Integer.valueOf(2));
    }

    @Test
    public void testWhitespaceIgnored() {
        Map<Character, Integer> result = CharacterFrequency.countCharacters("a a a");
        Assert.assertEquals(result.get('a'), Integer.valueOf(3));
    }
}
