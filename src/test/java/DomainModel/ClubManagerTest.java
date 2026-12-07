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
}