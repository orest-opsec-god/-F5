package homework.h11;

// https://leetcode.com/problems/majority-element/
public class T2 {
  public int majorityElement(int[] nums) {
    int candidate = nums[0];
    int votes = 0;
    for (int value : nums) {
      if (votes == 0) {
        candidate = value;
      }
      if (value == candidate) {
        votes++;
      } else {
        votes--;
      }
    }
    return candidate;
  }
}
