package SuperFilter;

public class SuperFilter {
    public static <T> T[] filter(T[] array, Filter<T> filter) {
        Class<?> componentType = array.getClass().getComponentType();
        @SuppressWarnings("unchecked")
        T[] result = (T[]) java.lang.reflect.Array.newInstance(componentType, array.length);
        for (int i = 0; i < array.length; i++) {
            result[i] = filter.apply(array[i]);
        }
        return result;
    }
}
