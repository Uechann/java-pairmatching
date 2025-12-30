package pairmatching.global.util;

import pairmatching.domain.model.Level;
import pairmatching.domain.model.Mission;
import pairmatching.domain.repository.MissionRepository;

import java.util.ArrayList;
import java.util.List;

public class InitialService {
    private final MissionRepository missionRepository;

    public InitialService(MissionRepository missionRepository) {
        this.missionRepository = missionRepository;
    }

    public void initialize() {
        List<Mission> missions = new ArrayList<>();
        missions.add(Mission.create(Level.LEVEL_1, "자동차경주"));
        missions.add(Mission.create(Level.LEVEL_1, "로또"));
        missions.add(Mission.create(Level.LEVEL_1, "숫자야구게임"));
        missions.add(Mission.create(Level.LEVEL_2, "장바구니"));
        missions.add(Mission.create(Level.LEVEL_2, "결제"));
        missions.add(Mission.create(Level.LEVEL_2, "지하철노선도"));
        missions.add(Mission.create(Level.LEVEL_4, "성능개선"));
        missions.add(Mission.create(Level.LEVEL_4, "배포"));
        missionRepository.saveAll(missions);
    }
}
