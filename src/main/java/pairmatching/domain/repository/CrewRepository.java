package pairmatching.domain.repository;

import pairmatching.domain.model.Course;
import pairmatching.domain.model.Crew;

import java.util.ArrayList;
import java.util.List;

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
}
