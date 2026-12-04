package homework.h012;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Homework012Test {
  @Test
  void heightChecker() {
    assertEquals(3, new T1().heightChecker(new int[] {1, 1, 4, 2, 1, 3}));
    assertEquals(0, new T1().heightChecker(new int[] {1, 2, 3}));
  }

  @Test
  void relativeSortArray() {
    assertArrayEquals(
        new int[] {2, 2, 2, 1, 4, 3, 3, 9, 6, 7, 19},
        new T2()
            .relativeSortArray(
                new int[] {2, 3, 1, 3, 2, 4, 6, 7, 9, 2, 19}, new int[] {2, 1, 4, 3, 9, 6}));
    assertArrayEquals(
        new int[] {3, 1, 2}, new T2().relativeSortArray(new int[] {2, 1, 3}, new int[] {3}));
  }
}
