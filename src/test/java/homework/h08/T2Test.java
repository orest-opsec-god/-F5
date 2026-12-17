package homework.h08;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 solution = new T2();

  @Test
  void countsDistinctIndexes() {
    assertThat(solution.countPairs(List.of(-1, 1, 2, 3, 1), 2)).isEqualTo(3);
  }

  @Test
  void countsNegativePairs() {
    assertThat(solution.countPairs(List.of(-6, 2, 5, -2, -7, -1, 3), -2)).isEqualTo(10);
  }

  @Test
  void needsTwoValues() {
    assertThat(solution.countPairs(List.of(50), -50)).isEqualTo(0);
  }

  @Test
  void countsEveryPair() {
    List<Integer> values = new ArrayList<>();
    for (int i = 0; i < 50; i++) {
      values.add(-50);
    }
    assertThat(solution.countPairs(values, 50)).isEqualTo(1225);
  }

  @Test
  void excludesEquality() {
    assertThat(solution.countPairs(List.of(1, 2), 3)).isEqualTo(0);
  }
}
