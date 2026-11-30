package ComparatorClasses;

import DomainModel.Member;

import java.util.Comparator;

public class MemberActivityTypeComparator implements Comparator<Member> {
    @Override
    public int compare(Member member1, Member member2) {
        return member1.getActivityType().compareTo(member2.getActivityType());
    }
}
