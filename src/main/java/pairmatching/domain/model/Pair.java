package pairmatching.domain.model;

import java.util.List;

public class Pair {
    private List<Crew> crews;

    private Pair(List<Crew> crews) {
        this.crews = crews;
    }

    public static Pair create(List<Crew> crews) {
        return new Pair(crews);
    }
}
