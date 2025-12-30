package pairmatching.domain;

import java.util.HashMap;
import java.util.Map;

public class CrewRepository {

    Map<String, Crew> crews = new HashMap<>();

    public CrewRepository() {}

    public void save(Crew crew) {
        crews.put(crew.getName(), crew);
    }
}
