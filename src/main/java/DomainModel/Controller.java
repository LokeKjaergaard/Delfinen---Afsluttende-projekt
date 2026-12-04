package DomainModel;

import Activities.Discipline;
import DataSource.FileHandler;

import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Controller {
    private final FileHandler fileHandler = new FileHandler();
    private final ClubManager clubManager = new ClubManager();
    private boolean changed = false;

    public void loadAll() throws FileNotFoundException {
        for (Member member : fileHandler.loadMembers()) {
            if (!clubManager.loadMember(member)) {
                throw new IllegalStateException("Could not load member" + member.getUUID());
            }
        }
        fileHandler.loadTrainingResults(clubManager.getMemberArrayList());
        fileHandler.loadCompetitionResults(clubManager.getMemberArrayList());
        fileHandler.loadPayments(clubManager.getMemberArrayList());

        // trainers must be loaded before teams, since teams refer to them
        if (new java.io.File("trainers.csv").exists()) {
            fileHandler.loadTrainers(clubManager.getTrainers());
            clubManager.syncNextTrainerId();
        }
        if (new java.io.File("teams.csv").exists()) {
            fileHandler.loadTeams(clubManager.getTeams(), this);
            clubManager.syncNextTeamNum();
        }
    }

    public ArrayList<Member> getMemberArrayList() {
        return clubManager.getMemberArrayList();
    }

    public int calculateExpectedIncome() {
        return clubManager.calculateExpectedIncome();
    }

    public void saveData() {
        fileHandler.saveMembers(clubManager.getMemberArrayList());
        fileHandler.saveTrainingResults(clubManager.getMemberArrayList());
        fileHandler.saveCompetitionResults(clubManager.getMemberArrayList());
        fileHandler.savePayments(clubManager.getMemberArrayList());
    public boolean saveData() throws FileNotFoundException {
        if (changed) {
            fileHandler.saveMembers(clubManager.getMemberArrayList());
            fileHandler.saveTrainingResults(clubManager.getMemberArrayList());
            fileHandler.saveCompetitionResults(clubManager.getMemberArrayList());
            fileHandler.savePayments(clubManager.getMemberArrayList());
            fileHandler.saveTrainers(clubManager.getTrainers());
            fileHandler.saveTeams(clubManager.getTeams());
            return true;
        }
        return false;

    }

    public boolean createMember(String name, LocalDate dateOfBirth, ActivityType activityType, List<Discipline> disciplines) {
        boolean result = clubManager.createMember(name, dateOfBirth, activityType, disciplines);
        if (result) {
            changed = true;
        }
        return result;
    }

    public boolean deleteMember(Member member) {
        boolean result = clubManager.deleteMember(member);
        if (result) {
            changed = true;
        }
        return result;
    }

    public boolean addTime(int uuid, Discipline discipline, double time, LocalDate date) {
        Member member = clubManager.findMemberByUUID(uuid);
        if (member instanceof Competitive_swimmer swimmer) {
            boolean result = swimmer.registerTrainingTime(discipline, date, time);
            changed = true;
            return result;
        }
        return false;
    }

    public boolean swimmerExists(int uuid) {
        Member member = clubManager.findMemberByUUID(uuid);
        return member instanceof Competitive_swimmer;
    }

    public double getBestTime(int uuid, Discipline discipline) {
        Member member = clubManager.findMemberByUUID(uuid);

        if (member instanceof Competitive_swimmer swimmer) {
            BestTime bestTime = swimmer.getBestTime(discipline);

            if (bestTime != null) {
                return bestTime.getTime();
            }
        }

        return 0;
    }

    public boolean isCompetitiveSwimmer(int uuid) {
        Member member = clubManager.findMemberByUUID(uuid);
        return member instanceof Competitive_swimmer;
    }

    public Competitive_swimmer getCompetitiveSwimmer(int uuid) {
        Member member = clubManager.findMemberByUUID(uuid);

        if (member instanceof Competitive_swimmer swimmer) {
            return swimmer;
        }
        return null;
    }

    public boolean addCompetitionResult(int uuid, String competitionName, LocalDate date, Discipline discipline, int placement, double time) {
        Member member = clubManager.findMemberByUUID(uuid);
        if (member instanceof Competitive_swimmer swimmer) {
            if (!swimmer.getDisciplines().contains(discipline)) {
                throw new IllegalArgumentException("The swimmer is not registered for this dislipline!");
            }
           CompetitionResult result = new CompetitionResult(competitionName, date, discipline, placement, time);
           swimmer.addCompetitionResult(result);
           changed = true;
           return true;
        }
        return false;
    }

    public ArrayList<Team> getTeams() {
        return clubManager.getTeams();
    }

    public ArrayList<Trainer> getTrainers() {
        return clubManager.getTrainers();
    }

    public Trainer getTrainerById(int id) {
        return clubManager.getTrainerById(id);
    }

    public Trainer createTrainer(String name) {
        Trainer trainer = clubManager.createTrainer(name);
        changed = true;
        return trainer;
    }

    public boolean createTeam(String teamName, ArrayList<Member> members, Trainer trainer, Member_type memberType) {
        boolean result = clubManager.createTeam(teamName, members, trainer, memberType);
        if (result) {
            changed = true;
        }
        return result;
    }


    public int registerPayment(int uuid, int paymentAmount) {
        Member member = clubManager.findMemberByUUID(uuid);

        if (member == null) {
            throw new IllegalArgumentException("Member does not exist");
        }

        int surplus = member.getPayments().registerPayment(paymentAmount);
        changed = true;
        return surplus;
    }

    public Member getMemberByUUID(int uuid) {
        return clubManager.findMemberByUUID(uuid);
    }

    public boolean addMemberToTeam(Team team, Member member) {
        boolean result = team.addMember(member);
        if (result) {
            changed = true;
        }
        return result;
    }

    public boolean removeMemberFromTeam(Team team, Member member) {
        boolean result = team.removeMember(member);
        if (result) {
            changed = true;
        }
        return result;
    }

    public Team getTeamById(int id) {
        return clubManager.getSingleTeamById(id);
    }



    public ArrayList<Competitive_swimmer> getDisciplineBestTime(Discipline discipline){
        return clubManager.getTop5(discipline);
    }
}
