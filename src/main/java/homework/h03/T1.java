package homework.h03;

// https://leetcode.com/problems/average-salary-excluding-the-minimum-and-maximum-salary/
public class T1 {
  public double average(int[] salary) {
    int minimum = Integer.MAX_VALUE;
    int maximum = Integer.MIN_VALUE;
    long sum = 0;
    for (int pay : salary) {
      minimum = Math.min(minimum, pay);
      maximum = Math.max(maximum, pay);
      sum += pay;
    }
    return (double) (sum - minimum - maximum) / (salary.length - 2);
  }
}
