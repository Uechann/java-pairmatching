package pairmatching.domain.repository;

import pairmatching.domain.model.Course;
import pairmatching.domain.model.Crew;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class CrewRepository {

    List<Crew> crews = new ArrayList<>();

    public CrewRepository() {}

    public void save(Crew crew) {
        crews.add(crew);
    }

    public List<Crew> findByCourse(Course course) {
        List<Crew> crewResult = new ArrayList<>();
        for (Crew crew : crews) {
            if (crew.getCourse().equals(course)) {
                crewResult.add(crew);
            }
        }

        return crewResult;
    }

    public List<String> findCrewNamesByCourse(Course course) {
        return crews.stream()
                .filter(crew -> crew.getCourse().equals(course))
                .map(Crew::getName)
                .collect(Collectors.toList());
    }

    public Optional<Crew> findByName(String name) {
        return crews.stream()
                .filter(crew -> crew.getName().equals(name))
                .findFirst();
    }
}
