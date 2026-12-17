package homework.h11;

// https://leetcode.com/problems/missing-number/
public class T1 {
  public int missingNumber(int[] nums) {
    int size = nums.length;
    int missing = size * (size + 1) / 2;
    for (int value : nums) {
      missing -= value;
    }
    return missing;
  }
}
