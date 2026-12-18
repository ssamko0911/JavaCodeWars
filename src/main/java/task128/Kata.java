package task128;

// https://www.codewars.com/kata/5d41e16d8bad42002208fe1a/train/java
public final class Kata {
    private static final char ZERO = '0';
    private static final char ONE = '1';

    private Kata() {}

    public static char[] moreZeros(String s) {
        return s.chars()
                .filter(ch -> {
                    String binaryAsString = Integer.toBinaryString(ch);
                    return countChars(ZERO, binaryAsString) > countChars(ONE, binaryAsString);
                })
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                .toString()
                .toCharArray();
    }

    public static int countChars(char target, String text) {
        return (int) text.chars()
                .filter(character -> character == target)
                .count();
    }
}
