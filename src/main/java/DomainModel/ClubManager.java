package DomainModel;

import Activities.Discipline;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ClubManager {
    private final ArrayList<Member> memberArrayList = new ArrayList<>();
    // the UUID list tracks all used UUIDs, in case we need to track it.
    private final ArrayList<Integer> UUIDArrayList = new ArrayList<>();
    private final ArrayList<Team> teams = new ArrayList<>();

    private final ArrayList<Trainer> trainers = new ArrayList<>();

    private int nextTeamNum = 0;
    private int nextTrainerId = 0;

    public ArrayList<Member> getCompetitiveSwimmers() {
        ArrayList<Member> competitiveSwimmers = new ArrayList<>();
        for (Member member : memberArrayList) {
            if (member instanceof Competitive_swimmer) {
                competitiveSwimmers.add(member);
            }
        }
        return competitiveSwimmers;
    }

    public ArrayList<Member> getMemberArrayList() {
        return memberArrayList;
    }

    public int calculateExpectedIncome() {
        int totalIncome = 0;
        for (Member member : memberArrayList) {
            totalIncome += member.calculateFee(LocalDate.now());
        }
        return totalIncome;
    }

    public ArrayList<Member> getMembersInArrears() {
        ArrayList<Member> arrears = new ArrayList<>();
        for (Member member : memberArrayList) {
            int owed = member.getPayments().getTotalOwed();
            if (owed > 0) {
                arrears.add(member);
            }
        }
        return arrears;
    }
    /**
     * Creates a new member, adds them to the memberArrayList and then remembers the UUID so it won't be used in the future.
     */
    public boolean createMember(String name, LocalDate dateOfBirth, ActivityType activityType, List<Discipline> disciplines) {
        int uuid = generateNextUUID();
        Member member;
        if (activityType == ActivityType.COMPETITIVE) {
            member = new Competitive_swimmer(name, dateOfBirth, activityType, uuid, disciplines);

        } else {
            member = new Member(name, dateOfBirth, activityType, uuid);
        }
        return memberArrayList.add(member);
    }

    public boolean loadMember(Member member) {
        if (member == null || UUIDArrayList.contains(member.getUUID())) {
            return false;
        }

        UUIDArrayList.add(member.getUUID());
        memberArrayList.add(member);
        return true;
    }

    public boolean deleteMember(Member member) {
        return memberArrayList.remove(member);
    }

    /**
     * Creates a new random integer from 0 to 99999999. If that id already exists then recursively do it again.
     *
     * @return A random integer from 0 to 99999999
     */
    private int generateNextUUID() {
        Random randomUUID = new Random();
        int nextUUID = randomUUID.nextInt(100000000);
        if (UUIDArrayList.contains(nextUUID)) {
            nextUUID = generateNextUUID();
        }
        UUIDArrayList.add(nextUUID);
        return nextUUID;

    }

    public Member findMemberByUUID(int uuid) {
        for (Member member : memberArrayList) {
            if (member.getUUID() == uuid) {
                return member;
            }
        }
        return null;
    }

    public ArrayList<Team> getTeams() {
        return teams;
    }

    public Member findMemberByName(String name) {
        for (Member member : memberArrayList) {
            if (member.getName().equalsIgnoreCase(name)) {
                return member;
            }
        }
        return null;
    }

    public Team getTeamByNum(int number) {
        return teams.get(number);
    }

    public ArrayList<Trainer> getTrainers() {
        return trainers;
    }

    public Trainer getTrainerById(int id) {
        for (Trainer trainer : trainers) {
            if (trainer.getId() == id) {
                return trainer;
            }
        }
        return null;
    }

    public Trainer createTrainer(String name) {
        Trainer trainer = new Trainer(nextTrainerId, name);
        trainers.add(trainer);
        nextTrainerId++;
        return trainer;
    }

    public void syncNextTrainerId() {
        for (Trainer trainer : trainers) {
            nextTrainerId = Math.max(nextTrainerId, trainer.getId() + 1);
        }
    }

    public boolean createTeam(String teamName, ArrayList<Member> members, Trainer trainer, Member_type memberType) {
        boolean result = teams.add(new Team(nextTeamNum, teamName, members, trainer, memberType));
        nextTeamNum++;
        return result;
    }

    public void syncNextTeamNum() {
        for (Team team : teams) {
            nextTeamNum = Math.max(nextTeamNum, team.getTeamNumber() + 1);
        }
    }

    public boolean deleteTeam(Team team) {
        return teams.remove(team);
    }

    public ArrayList<Member> getAllMembersByMemberType(boolean isJuniorTeam) {
        ArrayList<Member> resultList = new ArrayList<>();

        if (isJuniorTeam) {
            for (Member member : memberArrayList) {
                if (member.getMemberType(LocalDate.now()) == Member_type.JUNIOR) {
                    resultList.add(member);
                }
            }
        } else {
            for (Member member : memberArrayList) {
                if (member.getMemberType(LocalDate.now()) == Member_type.SENIOR) {
                    resultList.add(member);
                }
            }
        }
        return resultList;
    }

    public Team getSingleTeamById(int id) {
        for (Team team : teams) {
            if (team.getTeamNumber() == id) {
                return team;
            }
        }
        return null;
    }
    //method for getting the top list using the bubbleSort method call
    public ArrayList<Competitive_swimmer> getTop5(Discipline discipline) {

        ArrayList<Competitive_swimmer> swimmersWithTimes = new ArrayList<>();

        for (Member member : memberArrayList) {
            if (member instanceof Competitive_swimmer swimmer) {
                BestTime bestTime = swimmer.getBestTime(discipline);
                if (bestTime != null) {
                    swimmersWithTimes.add(swimmer);

                }
            }
        }
        bubbleSort(swimmersWithTimes, discipline);

        ArrayList<Competitive_swimmer> top5List = new ArrayList<>();

        for (int i = 0; i < Math.min(5, swimmersWithTimes.size()) ; i++){
            top5List.add(swimmersWithTimes.get(i));
        }

        return top5List;
    }


    //Bubble sort algoritme med temp variabel
    private void bubbleSort(ArrayList<Competitive_swimmer> swimmerWithTimes, Discipline discipline) {

        int size = swimmerWithTimes.size();

        for (int i = 0; i < size - 1; i++) {

            for (int j = 0; j < size - i - 1; j++) {
                if (swimmerWithTimes.get(j).getBestTime(discipline).getTime() > swimmerWithTimes.get(j + 1).getBestTime(discipline).getTime()) {
                    //              ↑ svømmer   ↑ BestTime-objekt       ↑ double
                    Competitive_swimmer temp = swimmerWithTimes.get(j);
                    swimmerWithTimes.set(j, swimmerWithTimes.get(j + 1));
                    swimmerWithTimes.set(j + 1, temp);
                }
            }
        }
    }
}
