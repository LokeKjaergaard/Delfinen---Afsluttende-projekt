package Users;

import Activities.Discipline;
import DomainModel.ActivityType;
import DomainModel.Competitive_swimmer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TimeUpdate {
    private Competitive_swimmer swimmer;

    @BeforeEach
    void setup() {
        swimmer = new Competitive_swimmer("Lars ", LocalDate.of(2002, 2, 24), ActivityType.PASSIVE, 4, List.of(Discipline.CRAWL));

    }

    @Test
    void betterTimeReplaceOldBestTime() {
        swimmer.registerTrainingTime(Discipline.CRAWL, LocalDate.now(), 65.12);
    }

    @Test
    void betterTimeReplacement() {
        swimmer.registerTrainingTime(Discipline.CRAWL, LocalDate.now(), 65.12);
        boolean result = swimmer.registerTrainingTime(Discipline.CRAWL, LocalDate.now(), 60.12);
        assertTrue(result);
        assertEquals(60.12, swimmer.getBestTime(Discipline.CRAWL).getBestTime(Discipline.CRAWL));

    }

    @Test
    void worseTimeDoesNotReplaceBestTime() {
        swimmer.registerTrainingTime(Discipline.CRAWL, LocalDate.now(), 65.12);
        boolean result = swimmer.registerTrainingTime(Discipline.CRAWL, LocalDate.now(), 68.24);
        assertFalse(result);
        assertEquals(65.12, swimmer.getBestTime(Discipline.CRAWL).getBestTime(Discipline.CRAWL));

    }
}
