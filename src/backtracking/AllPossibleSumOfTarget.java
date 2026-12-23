package backtracking;

import java.util.ArrayList;
import java.util.List;

public class AllPossibleSumOfTarget {


    static void findCombinations(int[] arr, int index, int target,
                                 List<Integer> current,
                                 List<List<Integer>> result) {

        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        if (index == arr.length || target < 0) {
            return;
        }

       
        current.add(arr[index]);
        findCombinations(arr, index + 1, target - arr[index],
                         current, result);

       
        current.remove(current.size() - 1);

        
        findCombinations(arr, index + 1, target, current, result);
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 7};
        int target = 7;

        List<List<Integer>> result = new ArrayList<>();

        findCombinations(arr, 0, target,
                         new ArrayList<>(), result);

        System.out.println(result);
    }
}
