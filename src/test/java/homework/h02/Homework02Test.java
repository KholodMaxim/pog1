package homework.h02;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class Homework02Test {
  @Test
  void addDigits() {
    assertEquals(2, new T1().addDigits(38));
    assertEquals(0, new T1().addDigits(0));
    assertEquals(9, new T1().addDigits(999));
  }

  @Test
  void isSameAfterReversals() {
    assertTrue(new T2().isSameAfterReversals(526));
    assertTrue(new T2().isSameAfterReversals(0));
    assertFalse(new T2().isSameAfterReversals(1800));
  }
}
