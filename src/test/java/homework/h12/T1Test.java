package homework.h12;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 solution = new T1();

  @Test
  void countsThreeMismatches() {
    assertThat(solution.heightChecker(new int[] {1, 1, 4, 2, 1, 3})).isEqualTo(3);
  }

  @Test
  void countsEveryPosition() {
    assertThat(solution.heightChecker(new int[] {5, 1, 2, 3, 4})).isEqualTo(5);
  }

  @Test
  void acceptsSortedHeights() {
    assertThat(solution.heightChecker(new int[] {1, 2, 3, 4, 5})).isEqualTo(0);
  }

  @Test
  void acceptsOneChild() {
    assertThat(solution.heightChecker(new int[] {1})).isEqualTo(0);
  }

  @Test
  void handlesLargestClass() {
    int[] values = new int[100];
    for (int i = 0; i < values.length; i++) {
      values[i] = 100;
    }
    assertThat(solution.heightChecker(values)).isEqualTo(0);
  }
}
