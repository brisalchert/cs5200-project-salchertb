package fitness.model;

/**
 * This class represents a parameter object for a workout in the Fitness Application.
 * Workouts have a name, a creator ID, a type, a duration, and a description.
 */
public class Workout {
  public final String name;
  public final int creatorId;
  public final WorkoutType workoutType;
  public final double duration;
  public final String description;

  /**
   * Returns a new WorkoutBuilder for creating immutable Workout objects.
   *
   * @return the builder
   */
  public static WorkoutBuilder getBuilder() {
    return new WorkoutBuilder();
  }

  private Workout(
      String name,
      int creatorId,
      WorkoutType workoutType,
      double duration,
      String description
  ) throws IllegalArgumentException {
    if (name == null || creatorId < 1 || duration <= 0 || description == null) {
      throw new IllegalArgumentException("Invalid parameters for workout constructor");
    }

    this.name = name;
    this.creatorId = creatorId;
    this.workoutType = workoutType;
    this.duration = duration;
    this.description = description;
  }

  /**
   * Builder class for customizing workout parameters before building an immutable Workout object.
   */
  public static class WorkoutBuilder {
    private String name;
    private int creatorId;
    private WorkoutType workoutType;
    private double duration;
    private String description;

    private WorkoutBuilder() {
      name = null;
      creatorId = -1;
      workoutType = null;
      duration = -1;
      description = null;
    }

    /**
     * Sets the name of the workout for this builder.
     *
     * @param name the name for the workout
     * @return the builder instance
     */
    public WorkoutBuilder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Sets the creator ID of the workout for this builder.
     *
     * @param creatorId the creator ID for the workout
     * @return the builder instance
     */
    public WorkoutBuilder creatorId(int creatorId) {
      this.creatorId = creatorId;
      return this;
    }

    /**
     * Sets the involvement level of the workout for this builder.
     *
     * @param workoutType the workout type for the workout
     * @return the builder instance
     */
    public WorkoutBuilder workoutType(WorkoutType workoutType) {
      this.workoutType = workoutType;
      return this;
    }

    /**
     * Sets the duration of the workout for this builder.
     *
     * @param duration the duration for the workout
     * @return the builder instance
     */
    public WorkoutBuilder duration(double duration) {
      this.duration = duration;
      return this;
    }

    /**
     * Sets the description of the workout for this builder.
     *
     * @param description the description for the workout
     * @return the builder instance
     */
    public WorkoutBuilder description(String description) {
      this.description = description;
      return this;
    }

    /**
     * Builds and returns an immutable Workout object using the fields of this builder.
     *
     * @return the built Workout instance
     */
    public Workout build() {
      return new Workout(name, creatorId, workoutType, duration, description);
    }
  }
}
