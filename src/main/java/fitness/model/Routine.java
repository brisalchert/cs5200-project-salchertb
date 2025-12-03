package fitness.model;

/**
 * This class represents a parameter object for a workout routine in the Fitness Application.
 * Routines have a name, a creator ID, an involvement level, and a description.
 */
public class Routine {
  public final String name;
  public final int creatorId;
  public final InvolvementLevel involvementLevel;
  public final String description;

  /**
   * Returns a new RoutineBuilder for creating immutable Routine objects.
   *
   * @return the builder
   */
  public static RoutineBuilder getBuilder() {
    return new RoutineBuilder();
  }

  private Routine(
      String name,
      int creatorId,
      InvolvementLevel involvementLevel,
      String description
  ) throws IllegalArgumentException {
    if (name == null || creatorId < 1 || involvementLevel == null || description == null) {
      throw new IllegalArgumentException("Invalid parameters for routine constructor");
    }

    this.name = name;
    this.creatorId = creatorId;
    this.involvementLevel = involvementLevel;
    this.description = description;
  }

  /**
   * Builder class for customizing routine parameters before building an immutable Routine object.
   */
  public static class RoutineBuilder {
    private String name;
    private int creatorId;
    private InvolvementLevel involvementLevel;
    private String description;

    private RoutineBuilder() {
      name = null;
      creatorId = -1;
      involvementLevel = null;
      description = null;
    }

    /**
     * Sets the name of the routine for this builder.
     *
     * @param name the name for the routine
     * @return the builder instance
     */
    public RoutineBuilder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Sets the creator ID of the routine for this builder.
     *
     * @param creatorId the creator ID for the routine
     * @return the builder instance
     */
    public RoutineBuilder creatorId(int creatorId) {
      this.creatorId = creatorId;
      return this;
    }

    /**
     * Sets the involvement level of the routine for this builder.
     *
     * @param involvementLevel the involvement level for the routine
     * @return the builder instance
     */
    public RoutineBuilder involvementLevel(InvolvementLevel involvementLevel) {
      this.involvementLevel = involvementLevel;
      return this;
    }

    /**
     * Sets the description of the routine for this builder.
     *
     * @param description the description for the routine
     * @return the builder instance
     */
    public RoutineBuilder description(String description) {
      this.description = description;
      return this;
    }

    /**
     * Builds and returns an immutable Routine object using the fields of this builder.
     *
     * @return the built Routine instance
     */
    public Routine build() {
      return new Routine(name, creatorId, involvementLevel, description);
    }
  }
}
