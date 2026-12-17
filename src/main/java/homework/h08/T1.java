package homework.h08;

// https://leetcode.com/problems/max-consecutive-ones/
public class T1 {
  public int findMaxConsecutiveOnes(int[] nums) {
    int longest = 0;
    int current = 0;
    for (int value : nums) {
      if (value == 1) {
        current++;
        longest = Math.max(longest, current);
      } else {
        current = 0;
      }
    }
    return longest;
  }
}
