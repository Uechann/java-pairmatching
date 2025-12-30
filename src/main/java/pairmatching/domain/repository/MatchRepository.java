package pairmatching.domain.repository;

import pairmatching.domain.model.Match;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

import static pairmatching.global.exception.ErrorMessage.ID_SET_FAIL;

public class MatchRepository {
    private final Map<Long, Match> matches = new HashMap<>();
    private final AtomicLong sequense = new AtomicLong(0L);

    public MatchRepository() {}

    public void save(Match match) {
        setIdByReflection(match, sequense.incrementAndGet());
        matches.put(match.getId(), match);
    }

    private void setIdByReflection(Match match, Long id) {
        try {
            Field idField = Match.class.getDeclaredField("id");
            idField.setAccessible(true);
            idField.set(match, id);

        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new IllegalStateException(ID_SET_FAIL.getMessage());
        }
    }
}
