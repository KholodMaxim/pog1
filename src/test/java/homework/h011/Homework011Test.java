package homework.h011;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Homework011Test {
  @Test
  void missingNumber() {
    assertEquals(2, new T1().missingNumber(new int[] {3, 0, 1}));
    assertEquals(2, new T1().missingNumber(new int[] {0, 1}));
    assertEquals(0, new T1().missingNumber(new int[] {1}));
  }

  @Test
  void majorityElement() {
    assertEquals(3, new T2().majorityElement(new int[] {3, 2, 3}));
    assertEquals(2, new T2().majorityElement(new int[] {2, 2, 1, 1, 1, 2, 2}));
    assertEquals(1, new T2().majorityElement(new int[] {1}));
  }
}
