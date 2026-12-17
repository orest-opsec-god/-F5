package homework.h03;

// https://leetcode.com/problems/divisible-and-non-divisible-sums-difference/
public class T2 {
  public int differenceOfSums(int limit, int divisor) {
    int sum = 0;
    for (int i = 1; i <= limit; i++) {
      if (i % divisor == 0) {
        sum -= i;
      } else {
        sum += i;
      }
    }
    return sum;
  }
}
