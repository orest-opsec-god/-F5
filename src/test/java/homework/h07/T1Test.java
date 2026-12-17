package homework.h07;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 solution = new T1();

  @Test
  void labelsThree() {
    assertThat(solution.fizzBuzz(3)).isEqualTo(List.of("1", "2", "Fizz"));
  }

  @Test
  void labelsFive() {
    assertThat(solution.fizzBuzz(5)).isEqualTo(List.of("1", "2", "Fizz", "4", "Buzz"));
  }

  @Test
  void combinesAtFifteen() {
    assertThat(solution.fizzBuzz(15))
        .isEqualTo(
            List.of(
                "1",
                "2",
                "Fizz",
                "4",
                "Buzz",
                "Fizz",
                "7",
                "8",
                "Fizz",
                "Buzz",
                "11",
                "Fizz",
                "13",
                "14",
                "FizzBuzz"));
  }

  @Test
  void handlesOne() {
    assertThat(solution.fizzBuzz(1)).isEqualTo(List.of("1"));
  }

  @Test
  void handlesMaximum() {
    assertThat(solution.fizzBuzz(10_000)).hasSize(10_000).endsWith("Buzz");
  }
}
