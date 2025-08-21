import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        System.out.println("Hello World...");
        int[] arr = {2,7,11,15};
        int[] res = twoSum(arr, 9);
        if(res.length == 2) {
            System.out.println("Indices: "+ res[0]+", "+res[1]);
        } else {
            System.out.println("No solution found.");
        }
    }

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0;i < nums.length;i++) {
            int complement = target - nums[i];
            System.out.println(complement +" = "+ target +" - "+ nums[i]);
            if(map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i);
            System.out.println(map);
        }
        return new int[0];
    }
}