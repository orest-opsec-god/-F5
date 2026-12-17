package homework.h03;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 solution = new T1();

  @Test
  void excludesExtremes() {
    assertThat(solution.average(new int[] {4000, 3000, 1000, 2000})).isEqualTo(2500.0);
  }

  @Test
  void keepsMiddleSalary() {
    assertThat(solution.average(new int[] {1000, 2000, 3000})).isEqualTo(2000.0);
  }

  @Test
  void keepsFraction() {
    assertThat(solution.average(new int[] {1000, 1001, 1002, 1_000_000})).isEqualTo(1001.5);
  }

  @Test
  void handlesMaximumLength() {
    int[] values = new int[100];
    for (int i = 0; i < values.length; i++) {
      values[i] = 1000 + i;
    }
    assertThat(solution.average(values)).isEqualTo(1049.5);
  }
}
