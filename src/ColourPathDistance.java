import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ColourPathDistance {
    // array of map order, where deltai is the distance travelled, do a wrap around, helper function

    List<Character> distances = Arrays.asList('r', 'o', 'y', 'g', 'b', 'v');

    private int distanceBetweenColours(char start, char end) {
        int startI = distances.indexOf(start);
        int endI = distances.indexOf(end);

        if (startI == endI) {
            return distances.size();
        }

        if (startI > endI) {
            return distances.size() - startI + endI;
        }

        return endI - startI;
    }

    public int calculateTotalDistance(ArrayList<Character> map) {
        map.addFirst('r');

        if (map.size() < 2) {
            if (map.isEmpty()) {
                return 0;
            }

            return distances.indexOf(map.getFirst());
        }

        int total = 0;
        for (int i=1; i<map.size(); i++) {
            total += distanceBetweenColours(map.get(i-1), map.get(i));
        }

        return total;
    }

    public int calculateMaximumDistance(ArrayList<Character> map) {
        map.sort(Comparator.comparingInt((Character c) -> distanceBetweenColours('r', c)));

        int total = 0;
        char currentColour = 'r';

        while (!map.isEmpty()) {
            char next = popFurthestColour(currentColour, map);
            total += distanceBetweenColours(currentColour, next);
            currentColour = next;
        }

        return total;
    }

    private Character popFurthestColour(char current, ArrayList<Character> map) {
        int maxDistance = -1;
        char furthestChar = 'r';

        for (Character c : map) {
            int distance = distanceBetweenColours(current, c);
            if (distance > maxDistance) {
                maxDistance = distance;
                furthestChar = c;
            }
        }

        map.remove((Object) furthestChar);

        return furthestChar;
    }

}
