import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MostCommonIDs {
    public int getMultipliedMostCommonIds(List<Integer> list) {
        return this.getMultipliedCommonIds(list, true);
    }

    public int getMultipliedLeastCommonIds(List<Integer> list) {
        return this.getMultipliedCommonIds(list, false);
    }

    public int getMultipliedCommonIds(List<Integer> list, boolean highest) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int j : list) {
            int count = map.get(j) != null ? map.get(j) + 1 : 1;
            map.put(j, count);
        }

        var comparator = highest ? Map.Entry.<Integer,Integer>comparingByValue().reversed() : Map.Entry.<Integer,
                Integer>comparingByValue();

        var sorted = map.entrySet()
                .stream()
                .sorted(Map.Entry.<Integer,Integer>comparingByValue())
                .limit(3)
                .toList();

        int result = 1;
        for (Map.Entry<Integer, Integer> entry : sorted) {
            result *= entry.getKey();
        }

        return result;
    }
}