package homework.h07;

import java.util.ArrayList;
import java.util.List;

// https://leetcode.com/problems/fizz-buzz/
public class T1 {
  public List<String> fizzBuzz(int limit) {
    List<String> result = new ArrayList<>();
    for (int i = 1; i <= limit; i++) {
      if (i % 15 == 0) {
        result.add("FizzBuzz");
      } else if (i % 3 == 0) {
        result.add("Fizz");
      } else if (i % 5 == 0) {
        result.add("Buzz");
      } else {
        result.add(Integer.toString(i));
      }
    }
    return result;
  }
}
