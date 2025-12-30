package pairmatching.domain.model;

public class Crew {
    private final Course course;
    private final String name;

    private Crew(Course course, String name) {
        this.course = course;
        this.name = name;
    }

    public static Crew create(Course course, String name) {
        return new Crew(course, name);
    }

    public Course getCourse() {
        return course;
    }

    public String getName() {
        return name;
    }
}
