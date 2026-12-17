package homework.h02;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 solution = new T1();

  @Test
  void reducesThirtyEight() {
    assertThat(solution.addDigits(38)).isEqualTo(2);
  }

  @Test
  void keepsZero() {
    assertThat(solution.addDigits(0)).isEqualTo(0);
  }

  @Test
  void keepsNine() {
    assertThat(solution.addDigits(9)).isEqualTo(9);
  }

  @Test
  void handlesMaximum() {
    assertThat(solution.addDigits(Integer.MAX_VALUE)).isEqualTo(1);
  }
}
