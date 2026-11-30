package ComparatorClasses;

import DomainModel.Member;

import java.util.Comparator;

public class MemberTeamIDComparator implements Comparator<Member> {
    @Override
    public int compare(Member member1, Member member2) {
        return Integer.compare(member1.getAssignedTeam().getTeamNumber(), member2.getAssignedTeam().getTeamNumber());
    }
}
