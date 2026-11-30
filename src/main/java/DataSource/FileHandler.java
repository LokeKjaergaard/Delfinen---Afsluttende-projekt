package DataSource;

import Activities.Discipline;
import DomainModel.*;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import Membership.YearlyPayment;

public class FileHandler {
    private final String fileName;
    private final String HEADER = "UUID;name;dateOfBirth;activityType;disciplines";
    private final String TRAINING_HEADER = "UUID;discipline;time;date";
    private final String COMPETITION_HEADER = "UUID;competitionName;date;discipline;placement;time";
    private final String PAYMENT_HEADER = "UUID;year;amountOwed";

    public FileHandler(String fileName) {
        this.fileName = fileName;
    }

    public void saveMembers(List<Member> members) {

        try (PrintWriter writer = new PrintWriter(fileName)) {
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
        try (PrintWriter writer = new PrintWriter("training_results.csv")) {
            writer.println(TRAINING_HEADER);

            for (Member member : members) {
                if (member instanceof Competitive_swimmer swimmer) {
                    for (Discipline discipline : Discipline.values()) {
                        BestTime bestTime = swimmer.getBestTime(discipline);

                        if (bestTime != null) {
                            writer.println(member.getUUID() + ";" + discipline.name() + ";" + bestTime.getBestTime(discipline) + ";" + bestTime.getDate());
                        }
                    }
                }
            }
            if (writer.checkError()) {
                throw new IllegalStateException("Error writing training results");
            }

        } catch (IOException e) {
            throw new IllegalStateException("Error saving training results", e);
        }
    }

    public void saveCompetitionResults(List<Member> members) {
        try (PrintWriter writer = new PrintWriter("competition_results.csv")) {
            writer.println(COMPETITION_HEADER);

            for (Member member : members) {
                if (member instanceof Competitive_swimmer swimmer) {
                    for (CompetitionResult result : swimmer.getCompetitionResults()) {
                        writer.println(member.getUUID() + ";" + result.getCompetitionName() + ";" + result.getDate() + ";" + result.getDiscipline().name() + ";" + result.getPlacement() + ";" + result.getTime());
                    }
                }
            }

            if (writer.checkError()) {
                throw new IllegalStateException("Error writing competition results");
            }
        } catch (IOException e) {
            throw new IllegalStateException("Error saving competition results", e);
        }
    }

    public void savePayments(List<Member> members) {
        try (PrintWriter writer = new PrintWriter("payments.csv")) {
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
        File file = new File("training_results.csv");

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
        File file = new File("competition_results.csv");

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
                        CompetitionResult result = new CompetitionResult(competitionName,date,discipline,placement,time);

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
        File file = new File("payments.csv");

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

        File file = new File(fileName);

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
}
