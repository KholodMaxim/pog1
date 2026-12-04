package homework.h01;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Homework01Test {
  @Test
  void smallestEvenMultiple() {
    assertEquals(6, new T1().smallestEvenMultiple(3));
    assertEquals(4, new T1().smallestEvenMultiple(4));
    assertEquals(2, new T1().smallestEvenMultiple(1));
  }

  @Test
  void countOdds() {
    assertEquals(3, new T2().countOdds(3, 7));
    assertEquals(1, new T2().countOdds(8, 10));
    assertEquals(0, new T2().countOdds(2, 2));
    assertEquals(1, new T2().countOdds(1, 1));
  }
}
