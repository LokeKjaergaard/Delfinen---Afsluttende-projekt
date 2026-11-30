package ComparatorClasses;

import DomainModel.Member;

import java.util.Comparator;

public class MemberUUIDComparator implements Comparator<Member> {
    @Override
    public int compare(Member member1, Member member2) {
        return Integer.compare(member1.getUUID(), member2.getUUID());
    }
}
