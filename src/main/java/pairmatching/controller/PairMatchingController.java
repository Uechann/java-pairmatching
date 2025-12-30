package pairmatching.controller;

import pairmatching.global.util.FileService;

public class PairMatchingController {
    private final FileService fileService;

    public PairMatchingController(FileService fileService) {
        this.fileService = fileService;
    }

    public void run() {

        fileService.initialCrew();


    }
}
