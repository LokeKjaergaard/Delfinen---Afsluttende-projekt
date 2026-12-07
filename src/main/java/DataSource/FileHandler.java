package DataSource;

import Activities.Discipline;
import DomainModel.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintStream;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

import Membership.YearlyPayment;

public class FileHandler {
    private final String HEADER = "UUID;name;dateOfBirth;activityType;disciplines";
    private final String TRAINING_HEADER = "UUID;discipline;time;date";
    private final String COMPETITION_HEADER = "UUID;competitionName;date;discipline;placement;time";
    private final String PAYMENT_HEADER = "UUID;year;amountOwed";
    private final String TEAMS_HEADER = "name;id;memberType;trainer;memberUUID;discipline(s)";
    private final String TRAINERS_HEADER = "id;name";

    private final String trainerFile = "trainers.csv";
    private final String teamFile = "teams.csv";
    private final String memberFile = "members.csv";
    private final String paymentsFile = "payments.csv";
    private final String trainingFile = "training_results.csv";
    private final String competitionFile = "competition_results.csv";

    private int skippedLineCount;

    public int getSkippedLineCount() {
        return skippedLineCount;
    }

    public void saveMembers(List<Member> members) {

        try (PrintStream writer = new PrintStream(memberFile)) {
            writer.println(HEADER);

            for (Member member : members) {
                String line = member.getUUID() + ";" + member.getName() + ";" + member.getDateOfBirth() + ";" + member.getActivityType();

                String disciplines = "";
                if (member instanceof Competitive_swimmer swimmer) {
                    for (Discipline discipline : swimmer.getDisciplines()) {
                        if (!disciplines.isEmpty()) {
                            disciplines += ",";
                        }
                        disciplines += discipline.name();

                    }
                }
                writer.println(line + ";" + disciplines);
            }

            if (writer.checkError()) {
                throw new IllegalStateException("Error writing members");
            }

        } catch (IOException e) {
            throw new IllegalStateException("error saving members", e);
        }

    }

    public void saveTrainingResults(List<Member> members) {
        try (PrintStream writer = new PrintStream(trainingFile)) {
            writer.println(TRAINING_HEADER);

            for (Member member : members) {
                if (member instanceof Competitive_swimmer swimmer) {
                    for (Discipline discipline : Discipline.values()) {
                        BestTime bestTime = swimmer.getBestTime(discipline);

                        if (bestTime != null) {
                            writer.println(member.getUUID() + ";" + discipline.name() + ";" + bestTime.getTime() + ";" + bestTime.getDate());
                        }
                    }
                }
            }
            writer.close();
            if (writer.checkError()) {
                throw new IllegalStateException("Error writing training results");
            }

        } catch (IOException e) {
            throw new IllegalStateException("Error saving training results", e);
        }
    }

    // Returns null if the line is an invalid trainer
    public Trainer parseTrainer(String line) {
        String[] fields = line.split(";", -1);
        if (fields.length != 2) {
            return null;
        }
        try {
            return new Trainer(Integer.parseInt(fields[0]), fields[1]);
        } catch (IllegalArgumentException e) {
            // Also NumberFormatException, which is a kind of IllegalArgumentException
            return null;
        }
    }

    public void saveTrainers(List<Trainer> trainers) throws FileNotFoundException {
        try (PrintStream output = new PrintStream(new File(trainerFile))) {
            output.println(TRAINERS_HEADER);
            for (Trainer trainer : trainers) {
                output.println(trainer.getId() + ";" + trainer.getName());
            }
        }
    }

    public List<Trainer> loadTrainers() throws FileNotFoundException {
        File file = new File(trainerFile);
        List<Trainer> trainers = new ArrayList<>();
        if (!file.exists()) {
            return trainers;
        }
        try (Scanner fileScanner = new Scanner(file)) {
            boolean isHeader = true;
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                Trainer trainer = parseTrainer(line);
                if (trainer != null) {
                    trainers.add(trainer);
                } else {
                    skippedLineCount++;
                }
            }
        }
        return trainers;
    }

    public void saveTeams(ArrayList<Team> teams) throws FileNotFoundException {
        try (PrintStream output = new PrintStream(new File(teamFile))) {
            output.println(TEAMS_HEADER);
            for (Team team : teams) {
                output.println(toCsvTeam(team));
            }
        }
    }

    public void saveCompetitionResults(List<Member> members) {
        try (PrintStream writer = new PrintStream(competitionFile)) {
            writer.println(COMPETITION_HEADER);

            for (Member member : members) {
                if (member instanceof Competitive_swimmer swimmer) {
                    for (CompetitionResult result : swimmer.getCompetitionResults()) {
                        writer.println(member.getUUID() + ";" + result.getCompetitionName() + ";" + result.getDate() + ";" + result.getDiscipline().name() + ";" + result.getPlacement() + ";" + result.getTime());
                    }
                }
            }
            writer.close();
            if (writer.checkError()) {
                throw new IllegalStateException("Error writing competition results");
            }
        } catch (IOException e) {
            throw new IllegalStateException("Error saving competition results", e);
        }
    }

    public void savePayments(List<Member> members) {
        try (PrintStream writer = new PrintStream(paymentsFile)) {
            writer.println(PAYMENT_HEADER);

            for (Member member : members) {
                for (YearlyPayment payment : member.getPayments().getMissingPayments()) {
                    writer.println(member.getUUID() + ";" + payment.getYear() + ";" + payment.getAmountOwed());
                }
            }

            if (writer.checkError()) {
                throw new IllegalStateException("Error writing payments");
            }
        } catch (IOException e) {
            throw new IllegalStateException("Error saving payments", e);
        }
    }

    public void loadTrainingResults(List<Member> members) {
        File file = new File(trainingFile);

        if (!file.exists()) {
            return;
        }

        try (Scanner scanner = new Scanner(file)) {

            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(";", -1);

                if (parts.length != 4) {
                    throw new IllegalStateException("Invalid training data " + line);
                }
                int uuid = Integer.parseInt(parts[0]);
                Discipline discipline = Discipline.valueOf(parts[1]);
                double time = Double.parseDouble(parts[2]);
                LocalDate date = LocalDate.parse(parts[3]);

                boolean found = false;

                for (Member member : members) {
                    if (member.getUUID() == uuid && member instanceof Competitive_swimmer swimmer) {
                        swimmer.addTime(discipline, new BestTime(time, date));
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    throw new IllegalStateException("Could not find swimmer with UUID " + uuid);
                }
            }

            if (scanner.ioException() != null) {
                throw new IllegalStateException("Error reading training results", scanner.ioException());
            }

        } catch (IOException e) {
            throw new IllegalStateException("Error loading training results", e);
        }
    }

    public void loadCompetitionResults(List<Member> members) {
        File file = new File(competitionFile);

        if (!file.exists()) {
            return;
        }

        try (Scanner scanner = new Scanner(file)) {

            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(";", -1);

                if (parts.length != 6) {
                    throw new IllegalStateException("Invalid competition data:" + line);
                }
                int uuid = Integer.parseInt(parts[0]);
                String competitionName = parts[1];
                LocalDate date = LocalDate.parse(parts[2]);
                Discipline discipline = Discipline.valueOf(parts[3]);
                int placement = Integer.parseInt(parts[4]);
                double time = Double.parseDouble(parts[5]);

                boolean found = false;

                for (Member member : members) {
                    if (member.getUUID() == uuid && member instanceof Competitive_swimmer swimmer) {
                        CompetitionResult result = new CompetitionResult(competitionName, date, discipline, placement, time);

                        swimmer.addCompetitionResult(result);
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    throw new IllegalStateException("Could not find swimmer with UUID " + uuid);
                }
            }
            if (scanner.ioException() != null) {
                throw new IllegalStateException("Error loading competition results", scanner.ioException());
            }
        } catch (IOException e) {
            throw new IllegalStateException("Error loading competition results", e);
        }
    }

    public void loadPayments(List<Member> members) {
        File file = new File(paymentsFile);

        if (!file.exists()) {
            return;
        }

        try (Scanner scanner = new Scanner(file)) {

            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }

            for (Member member : members) {
                member.getPayments().clearMissingPayments();
            }

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(";", -1);

                if (parts.length != 3) {
                    throw new IllegalStateException("Invalid payment data:" + line);
                }

                int uuid = Integer.parseInt(parts[0]);
                int year = Integer.parseInt(parts[1]);
                int amountOwed = Integer.parseInt(parts[2]);

                if (amountOwed < 0) {
                    throw new IllegalStateException("Invalid payment amount:" + line);
                }

                boolean found = false;

                for (Member member : members) {
                    if (member.getUUID() == uuid) {
                        member.getPayments().addMissingPayment(year, amountOwed);
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    throw new IllegalStateException("Could not find member with UUID" + uuid);
                }
            }
            if (scanner.ioException() != null) {
                throw new IllegalStateException("Error reading payments", scanner.ioException());
            }
        } catch (IOException e) {
            throw new IllegalStateException("Error loading payments", e);
        }
    }

    public ArrayList<Member> loadMembers() {
        ArrayList<Member> members = new ArrayList<>();

        File file = new File(memberFile);

        if (!file.exists()) {
            return members;
        }

        try (Scanner scanner = new Scanner(file)) {

            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(";", -1);

                if (parts.length != 5) {
                    throw new IllegalStateException("Invalid member data: " + line);
                }
                int uuid = Integer.parseInt(parts[0]);
                String name = parts[1];
                LocalDate dateOfBirth = LocalDate.parse(parts[2]);
                ActivityType activityType = ActivityType.valueOf(parts[3]);
                List<Discipline> disciplines = new ArrayList<>();

                if (!parts[4].isEmpty()) {
                    String[] disciplineParts = parts[4].split(",");
                    for (String discipline : disciplineParts) {
                        disciplines.add(Discipline.valueOf(discipline));
                    }
                }

                Member member;
                if (activityType == ActivityType.COMPETITIVE) {
                    member = new Competitive_swimmer(name, dateOfBirth, activityType, uuid, disciplines);

                } else {
                    member = new Member(name, dateOfBirth, activityType, uuid);
                }

                members.add(member);
            }
            if (scanner.ioException() != null) {
                throw new IllegalStateException("Error reading members", scanner.ioException());
            }

        } catch (IOException e) {
            throw new IllegalStateException("Error loading members", e);
        }
        return members;
    }

    public Team parseTeam(String line, Controller controller) {
        String[] fields = line.split(";", -1);
        if (fields.length != 6) {
            System.err.println("Skipping team line \"" + line + "\": expected 6 fields, got " + fields.length);
            return null;
        }
        try {
            String name = fields[0];
            int id = Integer.parseInt(fields[1]);
            String memberType = fields[2];
            Member_type memberTypeFinal;
            if (Objects.equals(memberType, "SENIOR")) {
                memberTypeFinal = Member_type.SENIOR;
            } else memberTypeFinal = Member_type.JUNIOR;
            int trainerUUID = Integer.parseInt(fields[3]);
            Trainer trainer = controller.getTrainerById(trainerUUID);
            if (trainer == null) {
                throw new IllegalArgumentException("trainer with id " + trainerUUID + " does not exist");
            }

            //parse uuid to integer arrayList.
            // get the members from the members list loaded before this method is called;
            ArrayList<Member> finalMembers = new ArrayList<>();
            if (!fields[4].isBlank()) {
                for (String stringUUID : fields[4].split(",")) {
                    Member member = controller.getMemberByUUID(Integer.parseInt(stringUUID.trim()));
                    if (member != null) {
                        finalMembers.add(member);
                    }
                }
            }

            ArrayList<Discipline> disciplines = new ArrayList<>();
            if (!fields[5].isBlank()) {
                for (String d : fields[5].split(",")) {
                    disciplines.add(Discipline.valueOf(d.trim()));
                }
            }

            Team team = new Team(id, name, finalMembers, trainer, memberTypeFinal);
            if (!disciplines.isEmpty()) {
                team.setDisciplines(disciplines);
            }
            for (Member member : finalMembers) {
                member.setAssignedTeam(team);
            }
            return team;

        } catch (IllegalArgumentException | DateTimeParseException e) {
            System.err.println("Skipping team line \"" + line + "\": " + e.getMessage());
            return null;
        }
    }


    private String toCsvTeam(Team team) {
        return team.getTeamName() + ";"
                + team.getTeamNumber() + ";"
                + team.getTeamMemberType() + ";"
                + team.getTeamTrainer().getId() + ";"
                + parseTeamMembersFromTeam(team) + ";"
                + parseDisciplineFromTeam(team);
    }


    private String parseTeamMembersFromTeam(Team team) {
        String output = "";
        ArrayList<Member> members = team.getAllTeamMembers();
        boolean isFirst = true;
        for (Member member : members) {
            if (isFirst) {
                output += member.getUUID();
                isFirst = false;
                continue;
            }
            output += "," + member.getUUID();
        }
        return output;
    }

    private String parseDisciplineFromTeam(Team team) {
        String output = "";
        ArrayList<Discipline> teamDisciplines = team.getTeamDisciplines();
        boolean isFirst = true;
        for (Discipline discipline : teamDisciplines) {
            if (isFirst) {
                output += discipline;
                isFirst = false;
                continue;
            }
            output += "," + discipline;
        }
        return output;
    }

    public ArrayList<Team> loadTeams(Controller controller) throws FileNotFoundException {
        ArrayList<Team> teams = new ArrayList<>();
        File file = new File(teamFile);
        if (!file.exists()) {
            return teams;
        }
        try (Scanner fileScanner = new Scanner(file)) {
            boolean isHeader = true;
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                Team team = parseTeam(line, controller);
                if (team == null) {
                    skippedLineCount++;
                } else {
                    teams.add(team);
                }
            }
        }
        return teams;
    }
}
