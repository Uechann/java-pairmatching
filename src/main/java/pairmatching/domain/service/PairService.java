package pairmatching.domain.service;

import camp.nextstep.edu.missionutils.Randoms;
import pairmatching.domain.model.*;
import pairmatching.domain.repository.CrewRepository;
import pairmatching.domain.repository.MatchRepository;
import pairmatching.domain.repository.MissionRepository;

import java.util.*;
import java.util.stream.Collectors;

import static pairmatching.global.exception.ErrorMessage.*;

public class PairService {

    private final MissionRepository missionRepository;
    private final CrewRepository crewRepository;
    private final MatchRepository matchRepository;

    public PairService(MissionRepository missionRepository, CrewRepository crewRepository, MatchRepository matchRepository) {
        this.missionRepository = missionRepository;
        this.crewRepository = crewRepository;
        this.matchRepository = matchRepository;
    }

    // 페어 매칭 기능
    public MatchResult matchPair(String matchingCondition) {
        // 과정(백, 프론트), 레벨(1,2,3,4,5), 미션(미션 이름들 검증) 검증
        String[] split = matchingCondition.split(",");
        String courseName = split[0].trim();
        String levelName = split[1].trim();
        String missionName = split[2].trim();
        validateMatchingCondition(courseName, levelName, missionName);

        Course course = Arrays.stream(Course.values())
                .filter(name -> name.getName().equals(courseName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(INVALID_COURSE.getMessage()));

        Level level = Arrays.stream(Level.values())
                .filter(name -> name.getName().equals(levelName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(INVALID_LEVEL.getMessage()));

        Mission mission = missionRepository.findByName(missionName)
                .orElseThrow(() -> new IllegalArgumentException(INVALID_MISSION.getMessage()));

        // test 코드에 맞춰서 List<String>으로 이름만 가져와서 순회하고 페어 매칭하기
        List<String> crewNames = crewRepository.findCrewNamesByCourse(course);
        List<String> shuffleCrewNames = Randoms.shuffle(crewNames);

        MatchResult matchResult = new MatchResult();
        long crewSize = shuffleCrewNames.size();
        for (int i = 0; i < crewSize; i += 2) {
            List<String> pairCrew = new ArrayList<>();
            PairResult pairResult = new PairResult();
            if (crewSize % 2 == 1 && i == crewSize - 3) {
                pairCrew.add(shuffleCrewNames.get(i));
                pairCrew.add(shuffleCrewNames.get(i + 1));
                pairCrew.add(shuffleCrewNames.get(i + 2));
            } else {
                pairCrew.add(shuffleCrewNames.get(i));
                pairCrew.add(shuffleCrewNames.get(i + 1));
            }

            for (String crewName : pairCrew) {
                pairResult.addCrew(crewName);
            }
            matchResult.addPair(pairResult);

            Pair pair = Pair.create(pairCrew);
            Match match = Match.create(course, level, mission, pair);
            matchRepository.save(match);
        }

        return matchResult;
    }

    // 페어 매칭 내역 조회 기능
    public void getPairResult() {

    }

    // 페어 초기화 기능
    public void resetPairs() {

    }

    private void validateMatchingCondition(String course, String level, String missionName) {
        List<String> courses = Arrays.stream(Course.values())
                .map(Course::getName)
                .collect(Collectors.toList());

        List<String> levels = Arrays.stream(Level.values())
                .map(Level::getName)
                .collect(Collectors.toList());

        Optional<Mission> mission = missionRepository.findByName(missionName);

        if (!courses.contains(course) || !levels.contains(level) || !mission.isPresent()) {
            throw new IllegalArgumentException(INVALID_INPUT.getMessage());
        }
    }

}
