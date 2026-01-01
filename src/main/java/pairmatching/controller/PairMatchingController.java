package pairmatching.controller;

import pairmatching.domain.model.MatchResult;
import pairmatching.domain.service.PairService;
import pairmatching.global.util.FileService;
import pairmatching.global.util.InitialService;
import pairmatching.view.InputView;
import pairmatching.view.OutputView;

import static pairmatching.global.util.Retry.retry;

public class PairMatchingController {
    private final FileService fileService;
    private final InitialService initialService;
    private final PairService pairService;
    private final InputView inputView;
    private final OutputView outputView;

    public PairMatchingController(
            FileService fileService,
            InitialService initialService,
            InputView inputView,
            PairService pairService,
            OutputView outputView) {
        this.fileService = fileService;
        this.initialService = initialService;
        this.pairService = pairService;
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        fileService.initialCrew();
        initialService.initialize();

        while (true) {
            String type = inputView.inputTypes();
            if (type.equals("1")) {
                MatchResult matchResult = retry(() -> {
                    String matchingCondition = inputView.inputMatchingCondition();
                    return pairService.matchPair(matchingCondition);
                });
                outputView.printMatchResult(matchResult);
            }

            if (type.equals("2")) {
                //TODO:
            }

            if (type.equals("3")) {
                //TODO
            }

            if (type.equals("Q")) {
                break;
            }
        }

    }
}
