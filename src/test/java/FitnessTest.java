import static org.junit.Assert.assertEquals;

import fitness.FitnessRunner;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.Test;

/**
 * This class represents the end-to-end tests for the Fitness Tracker app.
 */
public class FitnessTest {
  @Test
  public void testMain() {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    System.setOut(new PrintStream(out));
    FitnessRunner.main(new String[] {});

    StringBuilder expected = new StringBuilder();
    for (int i = 0; i < 10; i++) {
      expected.append(i).append(System.lineSeparator());
    }
    assertEquals(expected.toString(), out.toString());
  }
}
