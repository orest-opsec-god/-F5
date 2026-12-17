package homework.h02;

// https://leetcode.com/problems/add-digits/
public class T1 {
  public int addDigits(int number) {
    while (number >= 10) {
      int sum = 0;
      while (number > 0) {
        sum += number % 10;
        number /= 10;
      }
      number = sum;
    }
    return number;
  }
}
