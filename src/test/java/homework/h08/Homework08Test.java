package homework.h08;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class Homework08Test {
  @Test
  void findMaxConsecutiveOnes() {
    assertEquals(3, new T1().findMaxConsecutiveOnes(new int[] {1, 1, 0, 1, 1, 1}));
    assertEquals(0, new T1().findMaxConsecutiveOnes(new int[] {0, 0}));
  }

  @Test
  void countPairs() {
    assertEquals(3, new T2().countPairs(new ArrayList<>(List.of(-1, 1, 2, 3, 1)), 2));
    assertEquals(0, new T2().countPairs(new ArrayList<>(List.of(1)), 2));
  }
}
