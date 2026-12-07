package DataSource;

import DomainModel.ActivityType;
import DomainModel.Member;
import DomainModel.Team;
import DomainModel.Trainer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class FileHandlerTest {
    private final String trainerFile = "trainers.csv";
    private final String teamFile = "teams.csv";
    private final String memberFile = "members.csv";
    private final String paymentsFile = "payments.csv";
    private final String trainingFile = "training_results.csv";
    private final String competitionFile = "competition_results.csv";

    private ArrayList<Member> membersTest;


    @BeforeEach
    void setup() {
        membersTest = new ArrayList<>();
    }

    @AfterEach
    void deleteTestFiles() {
        new File(memberFile).delete();
        new File(trainerFile).delete();
        new File(paymentsFile).delete();
        new File(teamFile).delete();
        new File(trainingFile).delete();
        new File(competitionFile).delete();
    }

    @Test
    void saveMembers() {
        FileHandler fileHandler = new FileHandler();
        membersTest.add(new Member("test", LocalDate.parse("2020-09-09"), ActivityType.PASSIVE, 1));

        fileHandler.saveMembers(membersTest);

        ArrayList<Member> loaded = fileHandler.loadMembers();
        assertEquals(1, loaded.size());
    }
}