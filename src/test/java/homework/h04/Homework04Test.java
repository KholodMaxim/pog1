package homework.h04;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Homework04Test {
  @Test
  void hammingDistance() {
    assertEquals(2, new T1().hammingDistance(1, 4));
    assertEquals(0, new T1().hammingDistance(7, 7));
    assertEquals(3, new T1().hammingDistance(0, 7));
  }

  @Test
  void findComplement() {
    assertEquals(2, new T2().findComplement(5));
    assertEquals(0, new T2().findComplement(1));
    assertEquals(7, new T2().findComplement(8));
  }
}
