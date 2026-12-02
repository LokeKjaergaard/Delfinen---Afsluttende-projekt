package DomainModel;

import Activities.Discipline;
import DomainModel.BestTime;
import DomainModel.CompetitionResult;
import DomainModel.Competitive_swimmer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SwimmerResultsTest {

    private Competitive_swimmer swimmer;

    @BeforeEach
    void setUp() {
        swimmer = new Competitive_swimmer("Lasse Biede", LocalDate.of(2011,2,14), ActivityType.COMPETITIVE,1,List.of(Discipline.CRAWL,Discipline.BUTTERFLY));
    }

    @Test
    void getBestTrainingResult_ReturnsFastestTimeAndDate() {

        //Arrange
        LocalDate firstDate = LocalDate.of(2026,11,20);
        LocalDate bestDate = LocalDate.of(2026,11,22);
        LocalDate slowDate = LocalDate.of(2026,11,24);

        //Act
        swimmer.registerTrainingTime(Discipline.CRAWL, firstDate, 35.50);
        swimmer.registerTrainingTime(Discipline.CRAWL, bestDate, 32.45);
        swimmer.registerTrainingTime(Discipline.CRAWL, slowDate, 34.80);

        BestTime result = swimmer.getBestTime(Discipline.CRAWL);

        //Assert
        assertNotNull(result);

        //Tolerancen på 0.001 sekunder accepterer små afrundingsforskelle, da double ikke altid kan klare decimaltal helt præcist
        assertEquals(32.45, result.getBestTime(Discipline.CRAWL), 0.001);

        assertEquals(bestDate, result.getDate());
    }

    @Test
    void getCompetitionResults_returnsAllResults() {
        //Arrange
        CompetitionResult firstResult = new CompetitionResult("Danish Open", LocalDate.of(2026,11,27),Discipline.CRAWL,2,31.50);
        CompetitionResult secondResult = new CompetitionResult("Copenhagen Open", LocalDate.of(2026,11,29),Discipline.CRAWL,1,30.95);

        //Act
        swimmer.addCompetitionResult(firstResult);
        swimmer.addCompetitionResult(secondResult);

        List<CompetitionResult> results = swimmer.getCompetitionResults();

        //Assert
        assertEquals(2,results.size());
        assertTrue(results.contains(firstResult));
        assertTrue(results.contains(secondResult));
    }

    @Test
    void getResults_noResultsRegistered() {
        //Arrange
        //Svømmeren er allerede oprettet i setUp() uden resultater

        //Act
        BestTime trainingResult = swimmer.getBestTime(Discipline.CRAWL);
        List <CompetitionResult> competitionResults = swimmer.getCompetitionResults();

        //Assert
        assertNull(trainingResult);
        assertNotNull(competitionResults); //Listen med stævneresultater eksistere fra setUp()
        assertTrue(competitionResults.isEmpty());
    }
}
