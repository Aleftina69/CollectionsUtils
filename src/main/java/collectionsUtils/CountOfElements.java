package collectionsUtils;

import java.util.HashMap;
import java.util.Map;

public class CountOfElements {
    public static <T> Map<T, Integer> countOfElements(T[] array) {
        Map<T, Integer> countOfElements = new HashMap();
        for (T element : array) {
            countOfElements.put(element, countOfElements.getOrDefault(element, 0) + 1);
        }
        return countOfElements;
    }
}
