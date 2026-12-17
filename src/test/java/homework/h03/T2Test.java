package homework.h03;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 solution = new T2();

  @Test
  void subtractsMultiples() {
    assertThat(solution.differenceOfSums(10, 3)).isEqualTo(19);
  }

  @Test
  void addsAllWhenDivisorIsLarger() {
    assertThat(solution.differenceOfSums(5, 6)).isEqualTo(15);
  }

  @Test
  void subtractsEverything() {
    assertThat(solution.differenceOfSums(5, 1)).isEqualTo(-15);
  }

  @Test
  void handlesMinimum() {
    assertThat(solution.differenceOfSums(1, 1)).isEqualTo(-1);
  }

  @Test
  void handlesMaximum() {
    assertThat(solution.differenceOfSums(1000, 1000)).isEqualTo(498_500);
  }
}
