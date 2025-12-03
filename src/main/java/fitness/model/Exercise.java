package fitness.model;

/**
 * This class represents a parameter object for an exercise in the Fitness Application.
 * Exercises have a name, a difficulty, description, and an optional piece of exercise equipment.
 */
public class Exercise {
  public final String name;
  public final ExerciseDifficulty difficulty;
  public final String description;
  public final String equipmentName;

  /**
   * Returns a new ExerciseBuilder for creating immutable Exercise objects.
   *
   * @return the builder
   */
  public static ExerciseBuilder getBuilder() {
    return new ExerciseBuilder();
  }

  private Exercise(
      String name,
      ExerciseDifficulty difficulty,
      String description,
      String equipmentName
  ) throws IllegalArgumentException {
    if (name == null || difficulty == null || description == null) {
      throw new IllegalArgumentException("Invalid parameters for exercise constructor");
    }

    this.name = name;
    this.difficulty = difficulty;
    this.description = description;
    this.equipmentName = equipmentName;
  }

  /**
   * Builder class for customizing exercise parameters before building an immutable Exercise object.
   */
  public static class ExerciseBuilder {
    private String name;
    private ExerciseDifficulty difficulty;
    private String description;
    private String equipmentName;

    private ExerciseBuilder() {
      name = null;
      difficulty = null;
      description = null;
      equipmentName = null;
    }

    /**
     * Sets the name of the exercise for this builder.
     *
     * @param name the name for the exercise
     * @return the builder instance
     */
    public ExerciseBuilder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Sets the difficulty of the exercise for this builder.
     *
     * @param difficulty the difficulty for the exercise
     * @return the builder instance
     */
    public ExerciseBuilder difficulty(ExerciseDifficulty difficulty) {
      this.difficulty = difficulty;
      return this;
    }

    /**
     * Sets the description of the exercise for this builder.
     *
     * @param description the description for the exercise
     * @return the builder instance
     */
    public ExerciseBuilder description(String description) {
      this.description = description;
      return this;
    }

    /**
     * Sets the equipment name of the exercise for this builder.
     *
     * @param equipmentName the equipment name for the exercise
     * @return the builder instance
     */
    public ExerciseBuilder equipmentName(String equipmentName) {
      this.equipmentName = equipmentName;
      return this;
    }

    /**
     * Builds and returns an immutable Exercise object using the fields of this builder.
     *
     * @return the built Exercise instance
     */
    public Exercise build() {
      return new Exercise(name, difficulty, description, equipmentName);
    }
  }
}
