package fitness.model;

/**
 * This class represents a parameter object for a piece of exercise equipment in the Fitness
 * Application. Equipment has a name, a minimum weight, a maximum weight, and usage instructions.
 */
public class Equipment {
  public final String name;
  public final double minWeight;
  public final double maxWeight;
  public final String instructions;

  /**
   * Returns a new EquipmentBuilder for creating immutable Equipment objects.
   *
   * @return the builder
   */
  public static EquipmentBuilder getBuilder() {
    return new EquipmentBuilder();
  }

  private Equipment(
      String name,
      double minWeight,
      double maxWeight,
      String instructions
  ) throws IllegalArgumentException {
    if (name == null || minWeight < 0 || maxWeight < 0 || instructions == null) {
      throw new IllegalArgumentException("Invalid parameters for equipment constructor");
    }

    this.name = name;
    this.minWeight = minWeight;
    this.maxWeight = maxWeight;
    this.instructions = instructions;
  }

  /**
   * Builder class for customizing equipment parameters before building an immutable Equipment
   * object.
   */
  public static class EquipmentBuilder {
    private String name;
    private double minWeight;
    private double maxWeight;
    private String instructions;

    private EquipmentBuilder() {
      name = null;
      minWeight = -1;
      maxWeight = -1;
      instructions = null;
    }

    /**
     * Sets the name of the equipment for this builder.
     *
     * @param name the name for the equipment
     * @return the builder instance
     */
    public EquipmentBuilder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Sets the minimum weight of the equipment for this builder.
     *
     * @param minWeight the minimum weight for the equipment
     * @return the builder instance
     */
    public EquipmentBuilder minWeight(double minWeight) {
      this.minWeight = minWeight;
      return this;
    }

    /**
     * Sets the maximum weight of the equipment for this builder.
     *
     * @param maxWeight the maximum weight for the equipment
     * @return the builder instance
     */
    public EquipmentBuilder maxWeight(double maxWeight) {
      this.maxWeight = maxWeight;
      return this;
    }

    /**
     * Sets the usage instructions of the equipment for this builder.
     *
     * @param instructions the usage instructions for the equipment
     * @return the builder instance
     */
    public EquipmentBuilder instructions(String instructions) {
      this.instructions = instructions;
      return this;
    }

    /**
     * Builds and returns an immutable Equipment object using the fields of this builder.
     *
     * @return the built Equipment instance
     */
    public Equipment build() {
      return new Equipment(name, minWeight, maxWeight, instructions);
    }
  }
}
