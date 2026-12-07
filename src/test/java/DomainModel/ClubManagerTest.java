package DomainModel;

import Activities.Discipline;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ClubManagerTest {
    private ClubManager clubManager;

    @BeforeEach
    void setup() {
        clubManager = new ClubManager();
    }

    @Test
    void testCreation() {
        boolean result = clubManager.createMember("John", LocalDate.parse("2020-09-09"), ActivityType.PASSIVE, new ArrayList<>());
        assertTrue(result);
        assertFalse(clubManager.getMemberArrayList().isEmpty());
        Member member = clubManager.getMemberArrayList().getFirst();
        assertEquals("John", member.getName());
        assertEquals(LocalDate.parse("2020-09-09"), member.getDateOfBirth());
        assertEquals(ActivityType.PASSIVE, member.getActivityType());
        assertNotNull(member.getUUID());
    }

    @Test
    void testDeletion() {
        Member member = new Member("John", LocalDate.parse("2020-09-09"), ActivityType.PASSIVE, 0);
        clubManager.getMemberArrayList().add(member);
        assertFalse(clubManager.getMemberArrayList().isEmpty());

        boolean result = clubManager.deleteMember(member);
        assertTrue(result);
        assertTrue(clubManager.getMemberArrayList().isEmpty());
    }

    @Test
    void testFindMemberUUID() {
        clubManager.createMember("John", LocalDate.parse("2020-09-09"), ActivityType.PASSIVE,  List.of(Discipline.CRAWL));
        clubManager.createMember("Jane", LocalDate.parse("2008-07-01"), ActivityType.COMPETITIVE,  List.of(Discipline.CRAWL));

        int janeUUID = clubManager.getMemberArrayList().get(1).getUUID();

        Member result = clubManager.findMemberByUUID(janeUUID);
        assertNotNull(result);
        assertEquals("Jane", result.getName());
        assertEquals(LocalDate.parse("2008-07-01"), result.getDateOfBirth());
        assertEquals(ActivityType.COMPETITIVE, result.getActivityType());
    }

    @Test
    void testFindMemberByName() {
        clubManager.createMember("John", LocalDate.parse("2020-09-09"), ActivityType.PASSIVE, new ArrayList<>());
        clubManager.createMember("Jane", LocalDate.parse("2008-07-01"), ActivityType.PASSIVE, new ArrayList<>());

        Member result = clubManager.findMemberByName("John");

        assertNotNull(result);
        assertEquals("John", result.getName());
        assertEquals(LocalDate.parse("2020-09-09"), result.getDateOfBirth());
        assertEquals(ActivityType.PASSIVE, result.getActivityType());

    }

    @Test
    void testGetMembers() {
        assertNotNull(clubManager.getMemberArrayList());
    }

    @Test
    void testCalculateExpectedIncome() {
        //Arrange
        clubManager.createMember("Junior", LocalDate.now().minusYears(15), ActivityType.EXERCISER,List.of());
        clubManager.createMember("Senior", LocalDate.now().minusYears(30), ActivityType.EXERCISER,List.of());
        clubManager.createMember("Senior2", LocalDate.now().minusYears(65), ActivityType.EXERCISER,List.of());
        clubManager.createMember("Passive", LocalDate.now().minusYears(30), ActivityType.PASSIVE,List.of());

        //Act
        int expectedIncome = clubManager.calculateExpectedIncome();

        //Assert
        assertEquals(4300, expectedIncome);

    }

    @Test
    void testCalculateExpectedIncomeEmptyClub() {
        //Arrange - håndteres af @BeforeEach

        //Act
        int expectedIncome = clubManager.calculateExpectedIncome();

        //Assert
        assertEquals(0, expectedIncome);
    }


    private Competitive_swimmer addSwimmer(String name, Discipline discipline, double time) {
        clubManager.createMember(name, LocalDate.parse("2008-01-01"),
                ActivityType.COMPETITIVE, List.of(discipline));
        Competitive_swimmer s = (Competitive_swimmer) clubManager.getMemberArrayList().getLast();
        s.registerTrainingTime(discipline, LocalDate.now(), time);
        return s;
    }


    // ---------- getTop5 ----------

    @Test
    void getTop5_moreThanFive_returnsFiveFastestInOrder() {
        Competitive_swimmer s70 = addSwimmer("A", Discipline.CRAWL, 70.0);
        Competitive_swimmer s55 = addSwimmer("B", Discipline.CRAWL, 55.0);
        Competitive_swimmer s80 = addSwimmer("C", Discipline.CRAWL, 80.0);
        Competitive_swimmer s60 = addSwimmer("D", Discipline.CRAWL, 60.0);
        Competitive_swimmer s75 = addSwimmer("E", Discipline.CRAWL, 75.0);
        Competitive_swimmer s50 = addSwimmer("F", Discipline.CRAWL, 50.0);
        Competitive_swimmer s65 = addSwimmer("G", Discipline.CRAWL, 65.0);

        ArrayList<Competitive_swimmer> top5 = clubManager.getTop5(Discipline.CRAWL);

        assertEquals(5, top5.size());
        assertEquals(List.of(s50, s55, s60, s65, s70), top5);
        assertFalse(top5.contains(s75));
        assertFalse(top5.contains(s80));
    }

    @Test
    void getTop5_fewerThanFive_returnsAllSorted() {
        Competitive_swimmer slow = addSwimmer("Langsom", Discipline.CRAWL, 70.0);
        Competitive_swimmer fast = addSwimmer("Hurtig", Discipline.CRAWL, 55.0);
        Competitive_swimmer mid = addSwimmer("Mellem", Discipline.CRAWL, 62.0);

        ArrayList<Competitive_swimmer> top5 = clubManager.getTop5(Discipline.CRAWL);

        assertEquals(List.of(fast, mid, slow), top5);
    }

    @Test
    void getTop5_swimmerWithoutAnyTime_isExcluded() {
        Competitive_swimmer withTime = addSwimmer("Med tid", Discipline.CRAWL, 60.0);
        clubManager.createMember("Uden tid", LocalDate.parse("2008-01-01"),
                ActivityType.COMPETITIVE, List.of(Discipline.CRAWL));

        ArrayList<Competitive_swimmer> top5 = clubManager.getTop5(Discipline.CRAWL);

        assertEquals(List.of(withTime), top5);
    }

    @Test
    void getTop5_swimmerWithTimeInOtherDiscipline_isExcluded() {
        Competitive_swimmer crawler = addSwimmer("Crawl", Discipline.CRAWL, 60.0);
        addSwimmer("Ryg", Discipline.BACKSTROKE, 50.0); // ret til en anden af jeres discipliner

        ArrayList<Competitive_swimmer> top5 = clubManager.getTop5(Discipline.CRAWL);

        assertEquals(List.of(crawler), top5);
    }

    @Test
    void getTop5_nonCompetitiveMember_isIgnored() {
        Competitive_swimmer swimmer = addSwimmer("Konkurrence", Discipline.CRAWL, 60.0);
        clubManager.createMember("Motionist", LocalDate.parse("2008-01-01"),
                ActivityType.PASSIVE, new ArrayList<>());

        ArrayList<Competitive_swimmer> top5 = clubManager.getTop5(Discipline.CRAWL);

        assertEquals(List.of(swimmer), top5);
    }

    @Test
    void getTop5_noSwimmers_returnsEmptyList() {
        ArrayList<Competitive_swimmer> top5 = clubManager.getTop5(Discipline.CRAWL);

        assertNotNull(top5);
        assertTrue(top5.isEmpty());
    }


}






