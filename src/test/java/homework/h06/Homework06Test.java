package homework.h06;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class Homework06Test {
  @Test
  void isAnagram() {
    assertTrue(new T1().isAnagram("anagram", "nagaram"));
    assertFalse(new T1().isAnagram("rat", "car"));
    assertFalse(new T1().isAnagram("a", "aa"));
  }

  @Test
  void isPalindrome() {
    assertTrue(new T2().isPalindrome("A man, a plan, a canal: Panama"));
    assertFalse(new T2().isPalindrome("race a car"));
    assertTrue(new T2().isPalindrome(" "));
  }
}
