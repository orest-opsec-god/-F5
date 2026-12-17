package homework.h09;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 solution = new T1();

  @Test
  void countsTwoGroups() {
    assertThat(solution.numIdenticalPairs(new int[] {1, 2, 3, 1, 1, 3})).isEqualTo(4);
  }

  @Test
  void countsEqualPairs() {
    assertThat(solution.numIdenticalPairs(new int[] {1, 1, 1, 1})).isEqualTo(6);
  }

  @Test
  void ignoresUniqueValues() {
    assertThat(solution.numIdenticalPairs(new int[] {1, 2, 3})).isEqualTo(0);
  }

  @Test
  void handlesSingleValue() {
    assertThat(solution.numIdenticalPairs(new int[] {1})).isEqualTo(0);
  }

  @Test
  void countsAllPairs() {
    int[] values = new int[100];
    for (int i = 0; i < values.length; i++) {
      values[i] = 100;
    }
    assertThat(solution.numIdenticalPairs(values)).isEqualTo(4950);
  }
}
