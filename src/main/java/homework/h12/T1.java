package homework.h12;

import java.util.Arrays;

// https://leetcode.com/problems/height-checker/
public class T1 {
  public int heightChecker(int[] heights) {
    int[] sorted = heights.clone();
    Arrays.sort(sorted);
    int changes = 0;
    for (int i = 0; i < heights.length; i++) {
      if (heights[i] != sorted[i]) changes++;
    }
    return changes;
  }
}
