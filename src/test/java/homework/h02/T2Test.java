package homework.h02;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 solution = new T2();

  @Test
  void preservesInternalDigits() {
    assertThat(solution.isSameAfterReversals(526)).isTrue();
  }

  @Test
  void losesTrailingZeros() {
    assertThat(solution.isSameAfterReversals(1800)).isFalse();
  }

  @Test
  void preservesZero() {
    assertThat(solution.isSameAfterReversals(0)).isTrue();
  }

  @Test
  void rejectsMaximum() {
    assertThat(solution.isSameAfterReversals(1_000_000)).isFalse();
  }
}
