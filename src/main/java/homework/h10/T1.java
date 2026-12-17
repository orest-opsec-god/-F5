package homework.h10;

// https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/
public class T1 {
  public char kthCharacter(int position) {
    if (position == 1) {
      return 'a';
    }
    int half = 1;
    while (half * 2 < position) {
      half *= 2;
    }
    char previous = kthCharacter(position - half);
    return (char) (previous + 1);
  }
}
