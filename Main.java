import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;

class KidsWithCandies {
    public List<Boolean> kidsWithCandies(int[]candies, int extraCandies){

        int maxCandies = Arrays.stream(candies).max().getAsInt();
        List<Boolean> result = new ArrayList<>();

        for (int candy : candies) {
            result.add(candy + extraCandies >= maxCandies);
        }
        return result;
    }
    
}

public class Main {
    public static void main(String[] args) {
        KidsWithCandies solution = new KidsWithCandies();
        int[] candies = {2, 3, 5, 2, 3};
        int extraCandies = 3;
        List<Boolean> result = solution.kidsWithCandies(candies, extraCandies);
        System.out.println(result);
    }
}
