package homework.h05;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 solution = new T2();

  @Test
  void mergesAroundZero() {
    assertThat(solution.sortedSquares(new int[] {-4, -1, 0, 3, 10}))
        .isEqualTo(new int[] {0, 1, 9, 16, 100});
  }

  @Test
  void mergesMixedSigns() {
    assertThat(solution.sortedSquares(new int[] {-7, -3, 2, 3, 11}))
        .isEqualTo(new int[] {4, 9, 9, 49, 121});
  }

  @Test
  void squaresMinimum() {
    assertThat(solution.sortedSquares(new int[] {-10_000})).isEqualTo(new int[] {100_000_000});
  }

  @Test
  void squaresMaximum() {
    assertThat(solution.sortedSquares(new int[] {10_000})).isEqualTo(new int[] {100_000_000});
  }

  @Test
  void handlesLongestArray() {
    assertThat(solution.sortedSquares(new int[10_000])).isEqualTo(new int[10_000]);
  }
}
