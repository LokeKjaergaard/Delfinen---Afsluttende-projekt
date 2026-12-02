package ComparatorClasses;

import DomainModel.Member;

import java.time.LocalDate;
import java.util.Comparator;

public class MemberAgeComparator implements Comparator<Member> {
    @Override
    public int compare(Member member1, Member member2) {
        return Integer.compare(member1.getAge(LocalDate.now()), member2.getAge(LocalDate.now()));
    }
}
