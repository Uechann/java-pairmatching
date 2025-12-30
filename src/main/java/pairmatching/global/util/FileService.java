package pairmatching.global.util;

import pairmatching.domain.model.Course;
import pairmatching.domain.model.Crew;
import pairmatching.domain.repository.CrewRepository;

import java.io.*;

public class FileService {
    private final CrewRepository crewRepository;

    public FileService(CrewRepository crewRepository) {
        this.crewRepository = crewRepository;
    }

    public void initialCrew() {
        File backendCrew = new File("src/main/resources/backend-crew.md");
        File frontendCrew = new File("src/main/resources/frontend-crew.md");

        try (BufferedReader reader = new BufferedReader(new FileReader(backendCrew))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                Crew crew = Crew.create(Course.BACKEND, line);
                crewRepository.save(crew);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(frontendCrew))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Crew crew = Crew.create(Course.FRONTEND, line);
                crewRepository.save(crew);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
