package homework.h09;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class Homework09Test {
  @Test
  void numIdenticalPairs() {
    assertEquals(4, new T1().numIdenticalPairs(new int[] {1, 2, 3, 1, 1, 3}));
    assertEquals(0, new T1().numIdenticalPairs(new int[] {1, 2, 3}));
  }

  @Test
  void kidsWithCandies() {
    assertEquals(
        List.of(true, true, true, false, true),
        new T2().kidsWithCandies(new int[] {2, 3, 5, 1, 3}, 3));
    assertEquals(List.of(true), new T2().kidsWithCandies(new int[] {1}, 0));
  }
}
