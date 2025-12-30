package pairmatching.domain.repository;

import pairmatching.domain.model.Mission;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MissionRepository {
    List<Mission> missions = new ArrayList<>();

    public void saveAll(List<Mission> missionInputs) {
        missions.addAll(missionInputs);
    }

    public Optional<Mission> findByName(String name) {
        for (Mission mission : missions) {
            if (mission.getName().equals(name)){
                return Optional.of(mission);
            }
        }
        return Optional.empty();
    }
}
