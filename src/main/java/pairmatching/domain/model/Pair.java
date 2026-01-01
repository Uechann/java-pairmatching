package pairmatching.domain.model;

import java.util.List;

public class Pair {
    private List<String> crews;

    private Pair(List<String> crews) {
        this.crews = crews;
    }

    public static Pair create(List<String> crews) {
        return new Pair(crews);
    }
}
