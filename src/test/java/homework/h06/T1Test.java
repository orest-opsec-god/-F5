package homework.h06;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 solution = new T1();

  @Test
  void matchesReorderedLetters() {
    assertThat(solution.isAnagram("anagram", "nagaram")).isTrue();
  }

  @Test
  void rejectsDifferentLetters() {
    assertThat(solution.isAnagram("rat", "car")).isFalse();
  }

  @Test
  void rejectsUnequalLengths() {
    assertThat(solution.isAnagram("a", "aa")).isFalse();
  }

  @Test
  void matchesOneLetter() {
    assertThat(solution.isAnagram("z", "z")).isTrue();
  }

  @Test
  void matchesLongStrings() {
    assertThat(solution.isAnagram("a".repeat(50_000), "a".repeat(50_000))).isTrue();
  }
}
