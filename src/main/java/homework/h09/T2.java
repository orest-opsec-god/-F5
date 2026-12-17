package homework.h09;

import java.util.ArrayList;
import java.util.List;

// https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/
public class T2 {
  public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
    int most = 0;
    for (int count : candies) {
      most = Math.max(most, count);
    }
    List<Boolean> result = new ArrayList<>();
    for (int count : candies) {
      result.add(count + extraCandies >= most);
    }
    return result;
  }
}
