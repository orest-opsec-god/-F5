package homework.h04;

// https://leetcode.com/problems/number-complement/
public class T2 {
  public int findComplement(int number) {
    int mask = 0;
    int remaining = number;
    while (remaining > 0) {
      mask = (mask << 1) | 1;
      remaining = remaining >> 1;
    }
    return number ^ mask;
  }
}
