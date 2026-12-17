package homework.h11;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 solution = new T1();

  @Test
  void findsTwo() {
    assertThat(solution.missingNumber(new int[] {3, 0, 1})).isEqualTo(2);
  }

  @Test
  void findsUpperBound() {
    assertThat(solution.missingNumber(new int[] {0, 1})).isEqualTo(2);
  }

  @Test
  void findsEight() {
    assertThat(solution.missingNumber(new int[] {9, 6, 4, 2, 3, 5, 7, 0, 1})).isEqualTo(8);
  }

  @Test
  void findsZero() {
    assertThat(solution.missingNumber(new int[] {1})).isEqualTo(0);
  }

  @Test
  void handlesMaximum() {
    int[] values = new int[10000];
    for (int i = 0; i < values.length; i++) {
      values[i] = i;
    }
    assertThat(solution.missingNumber(values)).isEqualTo(10_000);
  }
}
