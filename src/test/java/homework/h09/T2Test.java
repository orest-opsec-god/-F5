package homework.h09;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 solution = new T2();

  @Test
  void includesTies() {
    assertThat(solution.kidsWithCandies(new int[] {2, 3, 5, 1, 3}, 3))
        .isEqualTo(List.of(true, true, true, false, true));
  }

  @Test
  void keepsOnlyLeader() {
    assertThat(solution.kidsWithCandies(new int[] {4, 2, 1, 1, 2}, 1))
        .isEqualTo(List.of(true, false, false, false, false));
  }

  @Test
  void allowsTwoLeaders() {
    assertThat(solution.kidsWithCandies(new int[] {12, 1, 12}, 10))
        .isEqualTo(List.of(true, false, true));
  }

  @Test
  void handlesSmallestGroup() {
    assertThat(solution.kidsWithCandies(new int[] {1, 100}, 50)).isEqualTo(List.of(false, true));
  }

  @Test
  void handlesLargestGroup() {
    int[] values = new int[100];
    for (int i = 0; i < values.length; i++) {
      values[i] = 100;
    }
    assertThat(solution.kidsWithCandies(values, 1)).hasSize(100).containsOnly(true);
  }
}
