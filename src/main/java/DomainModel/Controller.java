package DomainModel;

import Activities.Discipline;
import DataSource.FileHandler;
import Users.ActivityType;
import Users.BestTime;
import Users.Competitive_swimmer;
import Users.Member;

import java.time.LocalDate;
import java.util.ArrayList;

public class Controller {
    private final FileHandler fileHandler = new FileHandler("temp.csv");
    private final MemberManager memberManager = new MemberManager();
    private boolean changed = false;

    public Controller() {

    }

    public ArrayList<Member> getMemberArrayList() {
        return memberManager.getMemberArrayList();
    }

    public boolean createMember(String name, LocalDate dateOfBirth, ActivityType activityType) {
        boolean result = memberManager.createMember(name, dateOfBirth, activityType);
        if (result) {
            changed = true;
        }
        return result;
    }

    public boolean deleteMember(Member member) {
        boolean result = memberManager.deleteMember(member);
        if (result) {
            changed = true;
        }
        return result;
    }

    public boolean addTime(int uuid, Discipline discipline, double time, LocalDate date) {
        Member member = memberManager.findMember(uuid);
        if (member instanceof Competitive_swimmer swimmer) {
            boolean result = swimmer.registerTrainingTime(discipline, date, time);
            changed = true;
            return result;
        }
        return false;
    }

    public boolean swimmerExists(int uuid) {
        Member member = memberManager.findMember(uuid);
        return member instanceof Competitive_swimmer;
    }

    public double getBestTime(int uuid, Discipline discipline) {
        Member member = memberManager.findMember(uuid);

        if (member instanceof Competitive_swimmer swimmer) {
            BestTime bestTime = swimmer.getBestTime(discipline);

            if (bestTime != null) {
                return bestTime.getBestTime(discipline);
            }
        }

        return 0;
    }
}
