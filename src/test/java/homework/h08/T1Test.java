package homework.h08;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 solution = new T1();

  @Test
  void countsFinalRun() {
    assertThat(solution.findMaxConsecutiveOnes(new int[] {1, 1, 0, 1, 1, 1})).isEqualTo(3);
  }

  @Test
  void countsMiddleRun() {
    assertThat(solution.findMaxConsecutiveOnes(new int[] {1, 0, 1, 1, 0, 1})).isEqualTo(2);
  }

  @Test
  void handlesSingleZero() {
    assertThat(solution.findMaxConsecutiveOnes(new int[] {0})).isEqualTo(0);
  }

  @Test
  void handlesLongestRun() {
    int[] values = new int[100_000];
    for (int i = 0; i < values.length; i++) {
      values[i] = 1;
    }
    assertThat(solution.findMaxConsecutiveOnes(values)).isEqualTo(100_000);
  }
}
