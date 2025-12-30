package pairmatching.domain.model;

import java.util.ArrayList;
import java.util.List;

public class MatchResult {

    private List<PairResult> pairs = new ArrayList<>();

    public MatchResult() {}

    public void addPair(PairResult pair) {
        pairs.add(pair);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("페어 매칭 결과입니다.").append("\n");
        for (PairResult pair : pairs) {
            sb.append(pair.toString()).append("\n");
        }

        return sb.toString();
    }
}
