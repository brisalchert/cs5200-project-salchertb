package fitness.model;

/**
 * This class represents a parameter object for a user in the Fitness Application.
 * Users have a first and last name, a username, and optionally a body weight, age, and biological
 * sex.
 */
public class User {
  public final String firstName;
  public final String lastName;
  public final String username;
  public final Double bodyWeight;
  public final Integer age;
  public final BiologicalSex sex;

  /**
   * Returns a new ExerciseBuilder for creating immutable User objects.
   *
   * @return the builder
   */
  public static UserBuilder getBuilder() {
    return new UserBuilder();
  }

  private User(
      String firstName,
      String lastName,
      String username,
      Double bodyWeight,
      Integer age,
      BiologicalSex sex
  ) throws IllegalArgumentException {
    if (firstName == null || lastName == null || username == null) {
      throw new IllegalArgumentException("Invalid parameters for user constructor");
    }

    if (bodyWeight != null && bodyWeight <= 0) {
      throw new IllegalArgumentException("Invalid parameters for user constructor");
    }

    if (age != null && age < 13) {
      throw new IllegalArgumentException("Invalid parameters for user constructor");
    }

    this.firstName = firstName;
    this.lastName = lastName;
    this.username = username;
    this.bodyWeight = bodyWeight;
    this.age = age;
    this.sex = sex;
  }

  /**
   * Builder class for customizing user parameters before building an immutable User object.
   */
  public static class UserBuilder {
    private String firstName;
    private String lastName;
    private String username;
    private Double bodyWeight;
    private Integer age;
    private BiologicalSex sex;

    private UserBuilder() {
      firstName = null;
      lastName = null;
      username = null;
      bodyWeight = null;
      age = null;
      sex = null;
    }

    /**
     * Sets the first name of the user for this builder.
     *
     * @param firstName the first name for the user
     * @return the builder instance
     */
    public UserBuilder firstName(String firstName) {
      this.firstName = firstName;
      return this;
    }

    /**
     * Sets the last name of the user for this builder.
     *
     * @param lastName the last name for the user
     * @return the builder instance
     */
    public UserBuilder lastName(String lastName) {
      this.lastName = lastName;
      return this;
    }

    /**
     * Sets the username of the user for this builder.
     *
     * @param username the username for the user
     * @return the builder instance
     */
    public UserBuilder username(String username) {
      this.username = username;
      return this;
    }

    /**
     * Sets the body weight of the user for this builder.
     *
     * @param bodyWeight the body weight for the user
     * @return the builder instance
     */
    public UserBuilder bodyWeight(Double bodyWeight) {
      this.bodyWeight = bodyWeight;
      return this;
    }

    /**
     * Sets the age of the user for this builder.
     *
     * @param age the age for the user
     * @return the builder instance
     */
    public UserBuilder age(Integer age) {
      this.age = age;
      return this;
    }

    /**
     * Sets the sex of the user for this builder.
     *
     * @param sex the sex for the user
     * @return the builder instance
     */
    public UserBuilder sex(BiologicalSex sex) {
      this.sex = sex;
      return this;
    }

    /**
     * Builds and returns an immutable User object using the fields of this builder.
     *
     * @return the built User instance
     */
    public User build() {
      return new User(firstName, lastName, username, bodyWeight, age, sex);
    }
  }
}
