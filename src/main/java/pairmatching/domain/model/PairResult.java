package pairmatching.domain.model;

import java.util.ArrayList;
import java.util.List;

public class PairResult {

    private List<String> crews = new ArrayList<>();

    public PairResult() {}

    public PairResult(List<String> crews) {
        this.crews = crews;
    }

    public void addCrew(String crew) {
        crews.add(crew);
    }

    @Override
    public String toString() {
        return String.join(" : ", crews);
    }
}
