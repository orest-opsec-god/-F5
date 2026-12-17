package homework.h07;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 solution = new T2();

  @Test
  void reducesFourteen() {
    assertThat(solution.numberOfSteps(14)).isEqualTo(6);
  }

  @Test
  void halvesEight() {
    assertThat(solution.numberOfSteps(8)).isEqualTo(4);
  }

  @Test
  void reducesOddValue() {
    assertThat(solution.numberOfSteps(123)).isEqualTo(12);
  }

  @Test
  void stopsAtZero() {
    assertThat(solution.numberOfSteps(0)).isEqualTo(0);
  }

  @Test
  void handlesMaximum() {
    assertThat(solution.numberOfSteps(1_000_000)).isEqualTo(26);
  }
}
