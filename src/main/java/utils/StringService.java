package utils;

import java.util.Arrays;
import java.util.stream.Collectors;

public class StringService {

    public static String trimParentless(String word) {
        String new_word = word.chars().filter(
                f -> f != '[' && f != ']'
        ).collect(StringBuilder::new,
                StringBuilder::appendCodePoint,
                StringBuilder::append
        ).toString();
        return new_word;
    }
    public static String[] getUniqueStrings(String[] mass){
        return Arrays.stream(mass).distinct().toArray(String[]::new);
    }
}
