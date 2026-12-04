package homework.h010;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Homework010Test {
  @Test
  void kthCharacter() {
    assertEquals('a', new T1().kthCharacter(1));
    assertEquals('b', new T1().kthCharacter(5));
    assertEquals('c', new T1().kthCharacter(4));
  }

  @Test
  void reverseString() {
    char[] letters = {'h', 'e', 'l', 'l', 'o'};
    new T2().reverseString(letters);
    assertArrayEquals(new char[] {'o', 'l', 'l', 'e', 'h'}, letters);
    char[] single = {'a'};
    new T2().reverseString(single);
    assertArrayEquals(new char[] {'a'}, single);
  }
}
