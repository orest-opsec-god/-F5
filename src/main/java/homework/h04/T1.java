package homework.h04;

// https://leetcode.com/problems/hamming-distance/
public class T1 {
  public int hammingDistance(int first, int second) {
    int different = first ^ second;
    int distance = 0;
    while (different > 0) {
      distance += different & 1;
      different = different >> 1;
    }
    return distance;
  }
}
