package pairmatching.domain.model;

public class Mission {
    private final Level level;
    private final String name;

    private Mission(Level level, String name) {
        this.level = level;
        this.name = name;
    }

    public static Mission create(Level level, String name) {
        return new Mission(level, name);
    }

    public String getName() {
        return name;
    }
}
