package pairmatching.domain.model;

public class Match {
    private Long id;
    private final Course course;
    private final Level level;
    private final Mission mission;

    private Pair pair;

    private Match(Course course, Level level, Mission mission, Pair pair) {
        this.course = course;
        this.level = level;
        this.mission = mission;
    }

    public static Match create(Course course, Level level, Mission mission, Pair pair) {
        return new Match(course, level, mission, pair);
    }

    public Long getId() {
        return id;
    }

    public Course getCourse() {
        return course;
    }

    public Level getLevel() {
        return level;
    }

    public Mission getMission() {
        return mission;
    }

    public Pair getPair() {
        return pair;
    }
}
