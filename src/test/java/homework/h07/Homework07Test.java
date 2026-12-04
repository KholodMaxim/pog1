package homework.h07;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class Homework07Test {
  @Test
  void fizzBuzz() {
    assertEquals(List.of("1", "2", "Fizz", "4", "Buzz"), new T1().fizzBuzz(5));
    assertEquals("FizzBuzz", new T1().fizzBuzz(15).get(14));
    assertEquals(List.of("1"), new T1().fizzBuzz(1));
  }

  @Test
  void numberOfSteps() {
    assertEquals(6, new T2().numberOfSteps(14));
    assertEquals(0, new T2().numberOfSteps(0));
    assertEquals(1, new T2().numberOfSteps(1));
  }
}
