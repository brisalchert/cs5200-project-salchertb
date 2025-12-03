package fitness.model;

/**
 * This class represents a parameter object for an instructor in the Fitness Application.
 * Instructors have a first and last name, a social media name, a bio, and optionally a YouTube
 * URL.
 */
public class Instructor {
  public final String firstName;
  public final String lastName;
  public final String socialMediaName;
  public final String youtubeUrl;
  public final String bio;

  /**
   * Returns a new InstructorBuilder for creating immutable Instructor objects.
   *
   * @return the builder
   */
  public static InstructorBuilder getBuilder() {
    return new InstructorBuilder();
  }

  private Instructor(
      String firstName,
      String lastName,
      String socialMediaName,
      String youtubeUrl,
      String bio
  ) throws IllegalArgumentException {
    if (firstName == null || lastName == null || socialMediaName == null || bio == null) {
      throw new IllegalArgumentException("Invalid parameters for instructor constructor");
    }

    this.firstName = firstName;
    this.lastName = lastName;
    this.socialMediaName = socialMediaName;
    this.youtubeUrl = youtubeUrl;
    this.bio = bio;
  }

  /**
   * Builder class for customizing instructor parameters before building an immutable Instructor
   * object.
   */
  public static class InstructorBuilder {
    private String firstName;
    private String lastName;
    private String socialMediaName;
    private String youtubeUrl;
    private String bio;

    private InstructorBuilder() {
      firstName = null;
      lastName = null;
      socialMediaName = null;
      youtubeUrl = null;
      bio = null;
    }

    /**
     * Sets the first name of the instructor for this builder.
     *
     * @param firstName the first name for the instructor
     * @return the builder instance
     */
    public InstructorBuilder firstName(String firstName) {
      this.firstName = firstName;
      return this;
    }

    /**
     * Sets the last name of the instructor for this builder.
     *
     * @param lastName the last name for the instructor
     * @return the builder instance
     */
    public InstructorBuilder lastName(String lastName) {
      this.lastName = lastName;
      return this;
    }

    /**
     * Sets the social media name of the instructor for this builder.
     *
     * @param socialMediaName the social media name of the instructor
     * @return the builder instance
     */
    public InstructorBuilder socialMediaName(String socialMediaName) {
      this.socialMediaName = socialMediaName;
      return this;
    }

    /**
     * Sets the YouTube URL of the instructor for this builder.
     *
     * @param youtubeUrl the YouTube URL for the instructor
     * @return the builder instance
     */
    public InstructorBuilder youtubeUrl(String youtubeUrl) {
      this.youtubeUrl = youtubeUrl;
      return this;
    }

    /**
     * Sets the bio of the instructor for this builder.
     *
     * @param bio the bio for the instructor
     * @return the builder instance
     */
    public InstructorBuilder bio(String bio) {
      this.bio = bio;
      return this;
    }

    /**
     * Builds and returns an immutable Instructor object using the fields of this builder.
     *
     * @return the built Instructor instance
     */
    public Instructor build() {
      return new Instructor(firstName, lastName, socialMediaName, youtubeUrl, bio);
    }
  }
}
