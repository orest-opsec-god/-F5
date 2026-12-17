package homework.h11;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 solution = new T2();

  @Test
  void findsThree() {
    assertThat(solution.majorityElement(new int[] {3, 2, 3})).isEqualTo(3);
  }

  @Test
  void changesCandidate() {
    assertThat(solution.majorityElement(new int[] {2, 2, 1, 1, 1, 2, 2})).isEqualTo(2);
  }

  @Test
  void handlesMinimum() {
    assertThat(solution.majorityElement(new int[] {-1_000_000_000})).isEqualTo(-1_000_000_000);
  }

  @Test
  void handlesMaximum() {
    int[] values = new int[50_000];
    for (int i = 0; i < values.length; i++) {
      values[i] = 1_000_000_000;
    }
    assertThat(solution.majorityElement(values)).isEqualTo(1_000_000_000);
  }
}
