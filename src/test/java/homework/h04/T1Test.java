package homework.h04;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 solution = new T1();

  @Test
  void countsTwoBits() {
    assertThat(solution.hammingDistance(1, 4)).isEqualTo(2);
  }

  @Test
  void countsOneBit() {
    assertThat(solution.hammingDistance(3, 1)).isEqualTo(1);
  }

  @Test
  void matchesZeros() {
    assertThat(solution.hammingDistance(0, 0)).isEqualTo(0);
  }

  @Test
  void countsAllPositiveBits() {
    assertThat(solution.hammingDistance(0, Integer.MAX_VALUE)).isEqualTo(31);
  }
}
