package collectionsUtils;

import java.util.Arrays;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        String[] words = {"hello", "world", "java", "aqa"};
        String[] upperWords = CollectionUtils.filter(words, String::toUpperCase);
        System.out.println(Arrays.toString(upperWords));

        String[] wordsCount = {"a", "a", "b", "c", "d", "b", "d", "b"};
        Map<String, Integer> counted = CountOfElements.countOfElements(wordsCount);
        System.out.println(counted);
    }
}