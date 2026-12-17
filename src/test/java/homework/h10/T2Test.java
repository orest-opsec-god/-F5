package homework.h10;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 solution = new T2();

  @Test
  void reversesHello() {
    char[] letters = "hello".toCharArray();
    solution.reverseString(letters);
    assertThat(new String(letters)).isEqualTo("olleh");
  }

  @Test
  void reversesMixedCase() {
    char[] letters = "Hannah".toCharArray();
    solution.reverseString(letters);
    assertThat(new String(letters)).isEqualTo("hannaH");
  }

  @Test
  void keepsSingleCharacter() {
    char[] letters = "a".toCharArray();
    solution.reverseString(letters);
    assertThat(new String(letters)).isEqualTo("a");
  }

  @Test
  void handlesLongInput() {
    char[] letters = ("a".repeat(99_999) + "b").toCharArray();
    solution.reverseString(letters);
    assertThat(new String(letters)).isEqualTo("b" + "a".repeat(99_999));
  }
}
