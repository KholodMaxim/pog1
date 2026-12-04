package homework.h03;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Homework03Test {
  @Test
  void average() {
    assertEquals(2500.0, new T1().average(new int[] {4000, 3000, 1000, 2000}), 0.000001);
    assertEquals(2000.0, new T1().average(new int[] {1000, 2000, 3000}), 0.000001);
  }

  @Test
  void differenceOfSums() {
    assertEquals(19, new T2().differenceOfSums(10, 3));
    assertEquals(-15, new T2().differenceOfSums(5, 1));
    assertEquals(15, new T2().differenceOfSums(5, 6));
  }
}
