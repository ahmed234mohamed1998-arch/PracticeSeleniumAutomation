package AbstractComponents;

import java.util.Map;
import java.util.function.BiFunction;
import java.lang.reflect.Array;

public class DataUtils {

    /**
     * Generically converts a raw nested JSON map into an array of any custom Model type.
     * * @param rawItems    The raw Object from the data map (e.g., inputData.get("items"))
     * @param targetClass The class type of the array you want (e.g., ItemModel.class)
     * @param creator     A lambda mapping (key, value) -> new YourModel(key, value)
     * @return An array of type T
     */
    @SuppressWarnings("unchecked")
    public static <T> T[] convertToModelArray(Object rawItems, Class<T> targetClass, BiFunction<String, String, T> creator) {
        if (rawItems == null) {
            return (T[]) Array.newInstance(targetClass, 0);
        }

        // 1. Change cast to Map<String, Object> to perfectly match Jackson's runtime output
        Map<String, Object> itemsMap = (Map<String, Object>) rawItems;

        T[] modelArray = (T[]) Array.newInstance(targetClass, itemsMap.size());

        int index = 0;
        for (Map.Entry<String, Object> entry : itemsMap.entrySet()) {
            String key = entry.getKey();

            // 2. Safely cast or convert the Object value to a String
            String value = String.valueOf(entry.getValue());

            // 3. Now the types perfectly match your BiFunction<String, String, T>!
            modelArray[index] = creator.apply(key, value);
            index++;
        }

        return modelArray;
    }
}