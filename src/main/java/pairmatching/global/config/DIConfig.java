package pairmatching.global.config;

import pairmatching.controller.PairMatchingController;
import pairmatching.domain.CrewRepository;
import pairmatching.global.util.FileService;

public final class DIConfig {

    private final CrewRepository crewRepository = new CrewRepository();

    public CrewRepository crewRepository() {
        return crewRepository;
    }

    public FileService fileService() {
        return new FileService(crewRepository());
    }

    public PairMatchingController pairMatchingController() {
        return new PairMatchingController(fileService());
    }
}
