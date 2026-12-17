package homework.h04;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 solution = new T2();

  @Test
  void flipsThreeBits() {
    assertThat(solution.findComplement(5)).isEqualTo(2);
  }

  @Test
  void flipsOne() {
    assertThat(solution.findComplement(1)).isEqualTo(0);
  }

  @Test
  void flipsMaximum() {
    assertThat(solution.findComplement(Integer.MAX_VALUE)).isEqualTo(0);
  }

  @Test
  void flipsHighestPower() {
    assertThat(solution.findComplement(1 << 30)).isEqualTo((1 << 30) - 1);
  }
}
