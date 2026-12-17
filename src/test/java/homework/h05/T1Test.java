package homework.h05;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 solution = new T1();

  @Test
  void usesLargestAndSmallestPairs() {
    assertThat(solution.maxProductDifference(new int[] {5, 6, 2, 7, 4})).isEqualTo(34);
  }

  @Test
  void handlesRepeatedValues() {
    assertThat(solution.maxProductDifference(new int[] {4, 2, 5, 9, 7, 4, 8})).isEqualTo(64);
  }

  @Test
  void handlesFourExtremes() {
    assertThat(solution.maxProductDifference(new int[] {1, 1, 10_000, 10_000}))
        .isEqualTo(99_999_999);
  }

  @Test
  void handlesMaximumLength() {
    int[] values = new int[10_000];
    for (int i = 0; i < values.length; i++) {
      values[i] = 1;
    }
    assertThat(solution.maxProductDifference(values)).isEqualTo(0);
  }
}
