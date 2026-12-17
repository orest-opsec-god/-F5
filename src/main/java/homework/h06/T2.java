package homework.h06;

// https://leetcode.com/problems/valid-palindrome/
public class T2 {
  public boolean isPalindrome(String text) {
    int left = 0;
    int right = text.length() - 1;
    while (left < right) {
      char start = text.charAt(left);
      char end = text.charAt(right);
      if (!Character.isLetterOrDigit(start)) {
        left++;
      } else if (!Character.isLetterOrDigit(end)) {
        right--;
      } else {
        if (Character.toLowerCase(start) != Character.toLowerCase(end)) return false;
        left++;
        right--;
      }
    }
    return true;
  }
}
