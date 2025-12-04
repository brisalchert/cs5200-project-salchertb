package fitness.model;

import java.time.LocalDate;

/**
 * This class represents a parameter object for a logged performance of an exercise in the Fitness
 * Application. An Exercise Log has an exercise name, a date performed, and optionally a weight
 * lifted and repetitions performed.
 */
public class ExerciseLog {
  public final String name;
  public final LocalDate date;
  public final Double weight;
  public final Integer reps;

  /**
   * Returns a new ExerciseLogBuilder for creating immutable ExerciseLog objects.
   *
   * @return the builder
   */
  public static ExerciseLogBuilder getBuilder() {
    return new ExerciseLogBuilder();
  }

  private ExerciseLog(
      String name,
      LocalDate date,
      Double weight,
      Integer reps
  ) throws IllegalArgumentException {
    if (name == null || date == null) {
      throw new IllegalArgumentException("Invalid parameters for exercise log constructor");
    }

    this.name = name;
    this.date = date;
    this.weight = weight;
    this.reps = reps;
  }

  /**
   * Builder class for customizing exercise log parameters before building an immutable ExerciseLog
   * object.
   */
  public static class ExerciseLogBuilder {
    private String name;
    private LocalDate date;
    private Double weight;
    private Integer reps;

    private ExerciseLogBuilder() {
      name = null;
      date = null;
      weight = null;
      reps = null;
    }

    /**
     * Sets the exercise name of the exercise log for this builder.
     *
     * @param name the exercise name for the exercise log
     * @return the builder instance
     */
    public ExerciseLogBuilder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Sets the date of the exercise log for this builder.
     *
     * @param date the date for the exercise log
     * @return the builder instance
     */
    public ExerciseLogBuilder date(LocalDate date) {
      this.date = date;
      return this;
    }

    /**
     * Sets the weight lifted of the exercise log for this builder.
     *
     * @param weight the weight lifted for the exercise log
     * @return the builder instance
     */
    public ExerciseLogBuilder weight(Double weight) {
      this.weight = weight;
      return this;
    }

    /**
     * Sets the reps performed of the exercise log for this builder.
     *
     * @param reps the reps performed for the exercise log
     * @return the builder instance
     */
    public ExerciseLogBuilder reps(Integer reps) {
      this.reps = reps;
      return this;
    }

    /**
     * Builds and returns an immutable ExerciseLog object using the fields of this builder.
     *
     * @return the built ExerciseLog instance
     */
    public ExerciseLog build() {
      return new ExerciseLog(name, date, weight, reps);
    }
  }
}
