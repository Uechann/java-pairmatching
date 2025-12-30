package pairmatching;

import pairmatching.controller.PairMatchingController;
import pairmatching.global.config.DIConfig;

public class Application {
    public static void main(String[] args) {
        DIConfig diConfig = new DIConfig();
        PairMatchingController controller = diConfig.pairMatchingController();
        controller.run();
    }
}
