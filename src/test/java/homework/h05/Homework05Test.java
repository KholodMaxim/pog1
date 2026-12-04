package homework.h05;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Homework05Test {
  @Test
  void maxProductDifference() {
    assertEquals(34, new T1().maxProductDifference(new int[] {5, 6, 2, 7, 4}));
    assertEquals(0, new T1().maxProductDifference(new int[] {3, 3, 3, 3}));
  }

  @Test
  void sortedSquares() {
    assertArrayEquals(
        new int[] {0, 1, 9, 16, 100}, new T2().sortedSquares(new int[] {-4, -1, 0, 3, 10}));
    assertArrayEquals(new int[] {4}, new T2().sortedSquares(new int[] {-2}));
  }
}
