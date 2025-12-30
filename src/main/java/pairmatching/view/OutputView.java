package pairmatching.view;

import pairmatching.domain.model.MatchResult;

public class OutputView {

    public void printMatchResult(MatchResult matchResult) {
        System.out.println(matchResult.toString());
    }
}
