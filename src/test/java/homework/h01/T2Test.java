package homework.h01;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 solution = new T2();

  @Test
  void includesBothOddEndpoints() {
    assertThat(solution.countOdds(3, 7)).isEqualTo(3);
  }

  @Test
  void excludesEvenEndpoints() {
    assertThat(solution.countOdds(8, 10)).isEqualTo(1);
  }

  @Test
  void returnsZeroForZeroOnly() {
    assertThat(solution.countOdds(0, 0)).isEqualTo(0);
  }

  @Test
  void countsSingleOddValue() {
    assertThat(solution.countOdds(1, 1)).isEqualTo(1);
  }

  @Test
  void handlesFullRange() {
    assertThat(solution.countOdds(0, 1_000_000_000)).isEqualTo(500_000_000);
  }

  @Test
  void includesOddLowerBound() {
    assertThat(solution.countOdds(3, 4)).isEqualTo(1);
  }

  @Test
  void includesOddUpperBound() {
    assertThat(solution.countOdds(2, 3)).isEqualTo(1);
  }

  @Test
  void handlesMaximumOnly() {
    assertThat(solution.countOdds(1_000_000_000, 1_000_000_000)).isEqualTo(0);
  }
}
