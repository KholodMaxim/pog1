package homework.h011;

public class T1 {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int expected = n * (n + 1) / 2;
        int actual = 0;
        for (int x : nums) {
            actual += x;
        }
        return expected - actual;
    }
}