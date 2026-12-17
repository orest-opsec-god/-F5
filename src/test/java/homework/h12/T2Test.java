package homework.h12;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 solution = new T2();

  @Test
  void sortsRemainingValues() {
    assertThat(
            solution.relativeSortArray(
                new int[] {2, 3, 1, 3, 2, 4, 6, 7, 9, 2, 19}, new int[] {2, 1, 4, 3, 9, 6}))
        .isEqualTo(new int[] {2, 2, 2, 1, 4, 3, 3, 9, 6, 7, 19});
  }

  @Test
  void keepsCustomOrder() {
    assertThat(
            solution.relativeSortArray(new int[] {28, 6, 22, 8, 44, 17}, new int[] {22, 28, 8, 6}))
        .isEqualTo(new int[] {22, 28, 8, 6, 17, 44});
  }

  @Test
  void handlesSingleValue() {
    assertThat(solution.relativeSortArray(new int[] {1000}, new int[] {1000}))
        .isEqualTo(new int[] {1000});
  }

  @Test
  void handlesFullOrder() {
    int[] values = new int[1000];
    for (int i = 0; i < values.length; i++) {
      values[i] = i;
    }
    assertThat(solution.relativeSortArray(values.clone(), values.clone())).isEqualTo(values);
  }
}
