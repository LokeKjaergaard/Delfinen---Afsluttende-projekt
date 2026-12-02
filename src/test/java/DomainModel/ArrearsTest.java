package DomainModel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ArrearsTest {
    private ClubManager clubmanager;
    private Member member;
    @BeforeEach
    void setup(){
        clubmanager = new ClubManager();
        clubmanager.createMember("John", LocalDate.of(2002,2,23),ActivityType.PASSIVE,new ArrayList<>());

    member = clubmanager.getMemberArrayList().get(0);
    member.getPayments().addMissingPayment(2006, 700);

    }
    @Test
    void membersWithDebtShouldAppearInArrears(){
        ArrayList<Member> member = clubmanager.getMembersInArrears();
        assertFalse(member.isEmpty());
        for(Member members : member){

            int owed = members.getPayments().getTotalOwed();
            assertTrue(owed > 0);
        }


    }

}
