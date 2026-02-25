package collectionsUtils;

import java.lang.reflect.Array;
import java.util.Arrays;

public class CollectionUtils {
    public static <T> T[] filter(T[] array, Filter<T> filter) {
        T[] rslt = (T[]) Arrays.stream(array).
                map(filter::apply)
                .toArray(size -> (T[]) Array.newInstance(array.getClass()
                        .getComponentType(), size));
        return rslt;
    }
}