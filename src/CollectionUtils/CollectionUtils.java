package CollectionUtils;

import java.util.HashMap;
import java.util.Map;

public class CollectionUtils {
    public static <T> Map<T, Integer> countElements(T[] array) {
        Map<T, Integer> mapMap = new HashMap<>();
        for (T key : array) {
            mapMap.merge(key, 1, Integer::sum);
        }
        return mapMap;
    }
}