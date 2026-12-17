package homework.h12;

// https://leetcode.com/problems/relative-sort-array/
public class T2 {
  public int[] relativeSortArray(int[] first, int[] order) {
    int[] counts = new int[1001];
    for (int value : first) counts[value]++;
    int[] result = new int[first.length];
    int index = 0;
    for (int value : order) {
      while (counts[value] > 0) {
        result[index++] = value;
        counts[value]--;
      }
    }
    for (int i = 0; i < counts.length; i++) {
      while (counts[i] > 0) {
        result[index++] = i;
        counts[i]--;
      }
    }
    return result;
  }
}
