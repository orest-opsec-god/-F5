package homework.h06;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 solution = new T2();

  @Test
  void ignoresPunctuation() {
    assertThat(solution.isPalindrome("A man, a plan, a canal: Panama")).isTrue();
  }

  @Test
  void rejectsMismatch() {
    assertThat(solution.isPalindrome("race a car")).isFalse();
  }

  @Test
  void allowsSpace() {
    assertThat(solution.isPalindrome(" ")).isTrue();
  }

  @Test
  void skipsBothEnds() {
    assertThat(solution.isPalindrome("!aA?")).isTrue();
  }

  @Test
  void keepsDigits() {
    assertThat(solution.isPalindrome("0P")).isFalse();
  }

  @Test
  void handlesLongestText() {
    assertThat(solution.isPalindrome("a".repeat(200_000))).isTrue();
  }
}
