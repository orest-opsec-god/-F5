package homework.h05;

import java.util.Arrays;

// https://leetcode.com/problems/maximum-product-difference-between-two-pairs/
public class T1 {
  public int maxProductDifference(int[] nums) {
    int[] sorted = nums.clone();
    Arrays.sort(sorted);
    int size = sorted.length;
    return sorted[size - 1] * sorted[size - 2] - sorted[0] * sorted[1];
  }
}
