package UI;

import Activities.Discipline;
import DomainModel.Controller;
import DomainModel.Team;
import DomainModel.Trainer;
import DomainModel.Member_type;
import DomainModel.ActivityType;
import DomainModel.Competitive_swimmer;
import DomainModel.Member;
import DomainModel.BestTime;
import DomainModel.CompetitionResult;
import Users.User;
import Users.UserAccess;

import java.io.FileNotFoundException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.CancellationException;

public class UserInterface {
    private final Scanner scanner = new Scanner(System.in);
    private final Controller controller = new Controller();
    private User activeUser;

    private final User admin = new User(1, "admin", UserAccess.ADMIN);
    private final User ceo = new User(2, "ceo", UserAccess.CEO);
    private final User trainer = new User(3, "trainer", UserAccess.TRAINER);
    private final User cashier = new User(4, "cashier", UserAccess.CASHIER);

    public UserInterface() {
        try {
            int skippedLines = 0;

            controller.loadAll();
            skippedLines = controller.getSkippedLineCount();
            if (skippedLines != 0) {
                System.out.println("Some lines were skipped parsing some file(s)");
            }
        } catch (FileNotFoundException e) {
            System.out.println("One or more files were not found and were ignored. " + e.getMessage());
        } catch (IllegalStateException e) {
            System.out.println("An error occurred parsing a file. " + e.getMessage());
        } catch (Exception e) {
            System.out.println("An error occured while loading. " + e.getMessage());
        }
    }

    public void welcomeScreen() throws FileNotFoundException {
        while (true) {
            System.out.println();
            printTextWithBorder("Welcome");
            System.out.println("Login in by typing 'login <user>'. The <> must be omitted");
            System.out.println();
            System.out.println("Types of users:");
            System.out.println("- Admin - all tools available");
            System.out.println("- CEO - member management and trainer management");
            System.out.println("- Trainer - member, teams and time result management");
            System.out.println("- Cashier - financing");
            System.out.println("- Exit - saves and exits the program");

            String[] inputRaw = awaitInput(scanner, "Please select a user...").split(" ", 2);
            String command = inputRaw[0].toLowerCase();
            String arg;

            switch (command) {
                case "login" -> {
                    try {
                        arg = inputRaw[1].toLowerCase();
                    } catch (ArrayIndexOutOfBoundsException e) {
                        System.out.println("login is missing a chosen user. Type: 'login <user>' to login");
                        continue;
                    }

                    switch (arg) {
                        case "admin" -> login(admin);
                        case "ceo" -> login(ceo);
                        case "trainer" -> login(trainer);
                        case "cashier" -> login(cashier);
                        default -> System.out.println("That user does not exit!");
                    }
                }
                case "exit" -> {
                    exitMsg();
                    return;
                }
                default -> System.out.println("Unknown command!");
            }
        }
    }

    private void login(User user) {
        activeUser = user;
        System.out.println("Logged in as '" + activeUser.getUsername() + "'.");
        switch (activeUser.getAccess()) {
            case ADMIN -> startUIAdmin();
            case CEO -> startUICEO();
            case TRAINER -> startUITrainer();
            case CASHIER -> startUICashier();
            default -> System.out.println("Unknown user type!");
        }
    }

    private void logout() {
        System.out.println("Signing out. Goodbye!");
        activeUser = null;
    }

    private void startUIAdmin() {
        while (true) {
            if (activeUser == null) {
                return;
            }
            System.out.println();
            printTextWithBorder("ADMIN Main menu");
            System.out.println("Type 'help' for commands.");
            String input = awaitInput(scanner, "Please make your choice.").toLowerCase();
            switch (input) {
                case "create" -> createMember();
                case "members" -> listMembers();
                case "add time" -> addTime();
                case "fees" -> showAnnualFees();
                case "expected income" -> showExpectedIncome();
                case "arrears" -> viewArrears();
                case "register payment" -> registerPayment();
                case "add competition result" -> registerCompetitionResult();
                case "show results" -> showResults();
                case "create team" -> createTeam();
                case "show teams" -> promptListTeams();
                case "add member to team" -> addSingleMemberToTeam();
                case "show top5" -> showTop5();
                case "show trainers" -> showTrainers();
                case "help" -> printHelp();
                case "logout" -> logout();
                default -> System.out.println("Invalid command! Type 'help' for possible commands.");
            }
        }
    }

    private void startUICEO() {
        while (true) {
            if (activeUser == null) {
                return;
            }
            System.out.println();
            printTextWithBorder("CEO Main menu");
            System.out.println("Type 'help' for commands.");
            String input = awaitInput(scanner, "Please make your choice.").toLowerCase();
            switch (input) {
                case "create" -> createMember();
                case "members" -> listMembers();
                case "add time" -> addTime();
                case "arrears" -> viewArrears();
                case "create team" -> createTeam();
                case "show teams" -> promptListTeams();
                case "add member to team" -> addSingleMemberToTeam();
                case "show trainers" -> showTrainers();
                case "help" -> printHelp();
                case "logout" -> logout();
                default -> System.out.println("Invalid command! Type 'help' for possible commands.");
            }
        }
    }

    private void startUITrainer() {
        while (true) {
            if (activeUser == null) {
                return;
            }
            System.out.println();
            printTextWithBorder("Trainer Main menu");
            System.out.println("Type 'help' for commands.");
            String input = awaitInput(scanner, "Please make your choice.").toLowerCase();
            switch (input) {
                case "create" -> createMember();
                case "members" -> listMembers();
                case "add time" -> addTime();
                case "add competition result" -> registerCompetitionResult();
                case "show results" -> showResults();
                case "create team" -> createTeam();
                case "show teams" -> promptListTeams();
                case "add member to team" -> addSingleMemberToTeam();
                case "show top5" -> showTop5();
                case "help" -> printHelp();
                case "logout" -> logout();
                default -> System.out.println("Invalid command! Type 'help' for possible commands.");
            }
        }
    }

    private void startUICashier() {
        while (true) {
            if (activeUser == null) {
                return;
            }
            System.out.println();
            printTextWithBorder("Cashier Main menu");
            System.out.println("Type 'help' for commands.");
            String input = awaitInput(scanner, "Please make your choice.").toLowerCase();
            switch (input) {
                case "fees" -> showAnnualFees();
                case "arrears" -> viewArrears();
                case "register payment" -> registerPayment();
                case "help" -> printHelp();
                case "logout" -> logout();
                default -> System.out.println("Invalid command! Type 'help' for possible commands.");
            }
        }
    }

    private void exitMsg() throws FileNotFoundException {
        boolean saveResult = controller.saveData();
        if (saveResult) {
            System.out.println("Saved new data to file.");
        }
        System.out.println("Goodbye!");
    }

    // PLEASE: write any new commands in this section!
    private void printHelp() {
        switch (activeUser.getAccess()) {
            case ADMIN -> {
                System.out.println();
                printTextWithBorder("Possible commands");
                System.out.println("-|- create -|-");
                System.out.println("- create - creates a new member to the database.");
                System.out.println("- create team - creates a new team, which prompts you to fill out its info");
                System.out.println("- add time - create a new compilation time, for a given discipline, into the database");
                System.out.println("- add competition result - registers a competition result");
                System.out.println("- register payment - registers a member payment");
                System.out.println("- add member to team - adds a single member to a team of choice");

                System.out.println("-|- show -|-");
                System.out.println("- members - lists all current members");
                System.out.println("- show teams - Shows teams, either all teams, only juniors or seniors only");
                System.out.println("- show results - displays a swimmer's training and competition results");
                System.out.println("- fees - lists all members and their annual membership fees");
                System.out.println("- arrears - displays members with outstanding payments");
                System.out.println("- show top5 - shows the 5 fastest swimmers in a chosen discipline");

                System.out.println("-|- program -|-");
                System.out.println("- logout - logouts the current user and returns to the login screen.");
            }
            case CEO -> {
                System.out.println();
                printTextWithBorder("Possible commands");
                System.out.println("-|- create -|-");
                System.out.println("- create - creates a new member to the database.");
                System.out.println("- create team - creates a new team, which prompts you to fill out its info");

                System.out.println("-|- show -|-");
                System.out.println("- members - lists all current members");
                System.out.println("- show teams - Shows teams, either all teams, only juniors or seniors only");
                System.out.println("- show results - displays a swimmer's training and competition results");

                System.out.println("-|- program -|-");
                System.out.println("- logout - logouts the current user and returns to the login screen.");
            }
            case TRAINER -> {
                System.out.println();
                printTextWithBorder("Possible commands");
                System.out.println("-|- create -|-");
                System.out.println("- create - creates a new member to the database.");
                System.out.println("- create team - creates a new team, which prompts you to fill out its info");
                System.out.println("- add time - create a new compilation time, for a given discipline, into the database");
                System.out.println("- add competition result - registers a competition result");
                System.out.println("- add member to team - adds a single member to a team of choice");

                System.out.println("-|- show -|-");
                System.out.println("- members - lists all current members");
                System.out.println("- show teams - Shows teams, either all teams, only juniors or seniors only");
                System.out.println("- show results - displays a swimmer's training and competition results");
                System.out.println("- show top5 - shows the 5 fastest swimmers in a chosen discipline");

                System.out.println("-|- program -|-");
                System.out.println("- logout - logouts the current user and returns to the login screen.");
            }
            case CASHIER -> {
                System.out.println();
                printTextWithBorder("Possible commands");
                System.out.println("-|- create -|-");
                System.out.println("- register payment - registers a member payment");

                System.out.println("-|- show -|-");
                System.out.println("- fees - lists all members and their annual membership fees");
                System.out.println("- arrears - displays members with outstanding payments");
                System.out.println("- expected income - displays the total expected annual membership income");

                System.out.println("-|- program -|-");
                System.out.println("- logout - logouts the current user and returns to the login screen.");
            }
        }


    }

    private ActivityType parseActivityType() {
        while (true) {
            System.out.println();
            System.out.println("What kind of activity type is this member?");
            System.out.println("1. Passive");
            System.out.println("2. Exerciser");
            System.out.println("3. Competitive");
            int input = awaitInputInt(scanner, "Type in the corresponding number as seem above:");
            switch (input) {
                case 1 -> {
                    return ActivityType.PASSIVE;
                }
                case 2 -> {
                    return ActivityType.EXERCISER;
                }
                case 3 -> {
                    return ActivityType.COMPETITIVE;
                }
                case 0 -> throw new CancellationException();

                default -> System.out.println("That's not a valid choice. Try again.");
            }
        }
    }


    /**
     * Parses a LocalDate (date) based on action.
     *
     * @param action 0 = generic, 1 = reprompt if the date is in the future.
     * @return LocalDate
     */
    public LocalDate promptLocalDateFromString(int action, String text) {
        while (true) {
            try {
                LocalDate date = LocalDate.parse(awaitInput(scanner, text + " (YYYY-MM-DD)?"));
                switch (action) {
                    case 0 -> {
                        return date;
                    }
                    case 1 -> {
                        LocalDate currentDate = LocalDate.now();
                        if (date.isAfter(currentDate)) {
                            System.out.println("Date cannot be in the future!");
                            continue; // continue restarts the loop.
                        }
                        return date;
                    }
                    default -> throw new IllegalArgumentException(
                            "Invalid action!"
                    );
                }
            } catch (DateTimeException e) {
                System.out.println("Not a valid date! Try again.");
            } catch (Exception e) {
                System.out.println("Not a valid date!" + e.getMessage());
            }
        }
    }

    private String promptMemberName() {
        while (true) {
            String name = awaitInput(scanner, "Member name?");
            if (name.isEmpty()) {
                continue; // continue restarts the loop
            }
            return name;
        }
    }

    public String formatMember(Member member) {
        String name = member.getName();
        int age = member.getAge(LocalDate.now());
        int uuid = member.getUUID();
        Member_type memberType = member.getMemberType(LocalDate.now());
        ActivityType activityType = member.getActivityType();
        return uuid + " | " + name + " | " + age + " | " + memberType + " | " + activityType;
    }

    private static String awaitInput(Scanner scanner, String text) {
        // Await player input
        System.out.println();
        // don't write the message line if an empty text string is provided
        if (!text.isEmpty()) {
            System.out.println(text);
        }
        System.out.print("> ");
        return scanner.nextLine();
    }

    private static int awaitInputInt(Scanner scanner, String text) {
        // Keep asking until the player enters a valid integer
        while (true) {
            try {
                // reuse await input and parse it to an integer. Reprompts if the input isn't an integer.
                return Integer.parseInt(awaitInput(scanner, text).trim());
            } catch (NumberFormatException e) {
                System.out.println("That is not a whole number! Enter a whole number ex: 1, 2, 3 or 4");
            }
        }
    }


    private static boolean awaitInputBool(Scanner scanner, String text) {
        while (true) {
            String input = awaitInput(scanner, text + " (type yes/no)").toLowerCase();

            switch (input) {
                case "yes" -> {
                    return true;
                }
                case "no" -> {
                    return false;
                }
                default -> System.out.println("No a valid choice! (Only yes/no is allowed)");
            }
        }
    }


    private Discipline parseDiscipline(Scanner scanner) {
        while (true) {
            System.out.println();
            System.out.println("1. Crawl");
            System.out.println("2. Butterfly");
            System.out.println("3. Backstroke");
            System.out.println("4. Breaststroke");
            int input = awaitInputInt(scanner, "Which discipline?");
            switch (input) {
                case 1 -> {
                    return Discipline.CRAWL;
                }
                case 2 -> {
                    return Discipline.BUTTERFLY;
                }
                case 3 -> {
                    return Discipline.BACKSTROKE;
                }
                case 4 -> {
                    return Discipline.BREASTSTROKE;
                }
                default -> System.out.println("That's not a valid choice. Try again.");
            }
        }
    }

    private List<Discipline> parseDisciplines() {
        List<Discipline> chosen = new ArrayList<>();
        while (true) {
            System.out.println();
            System.out.println("Chosen so far: " + chosen);
            System.out.println("1. Crawl");
            System.out.println("2. Butterfly");
            System.out.println("3. Backstroke");
            System.out.println("4. Breaststroke");
            System.out.println("0. Done");
            int input = awaitInputInt(scanner, "Add a discipline:");

            Discipline d = null;
            switch (input) {
                case 0 -> {
                    if (chosen.isEmpty()) {
                        System.out.println("A competitive swimmer needs at least one discipline.");
                    } else {
                        return chosen;
                    }
                }
                case 1 -> d = Discipline.CRAWL;
                case 2 -> d = Discipline.BUTTERFLY;
                case 3 -> d = Discipline.BACKSTROKE;
                case 4 -> d = Discipline.BREASTSTROKE;
                default -> System.out.println("That's not a valid choice. Try again.");
            }
            if (d != null && !chosen.contains(d)) { // undgå dubletter
                chosen.add(d);
            }
        }
    }

    private static double awaitInputDouble(Scanner scanner, String text) {
        while (true) {
            try {
                // replace(",", ".") both comma and dot works now
                return Double.parseDouble(awaitInput(scanner, text).trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("That is not a number! Enter e.g. 32.45");
            }
        }
    }

    // command methods:

    private void createMember() {
        System.out.println("Creating a new member...");
        System.out.println("Please provide member info (name, date, activity):");

        try {
            String name = promptMemberName();
            LocalDate dateOfBirth = promptLocalDateFromString(1, "Date of birth");
            ActivityType activityType = parseActivityType();

            // Kun konkurrencesvømmere skal vælge discipliner
            List<Discipline> disciplines = new ArrayList<>();
            if (activityType == ActivityType.COMPETITIVE) {
                disciplines = parseDisciplines();
            }

            // creates the member and adds them to the memberList
            boolean result = controller.createMember(name, dateOfBirth, activityType, disciplines);
            // result handling, prints a message if it fails or not for some unknown reason.
            if (result) {
                System.out.println("Created the member");
            } else System.out.println("Creation failed");
        } catch (CancellationException e) {
            System.out.println("Cancelled creation");
        } catch (Exception e) {
            System.out.println("an error occurred. " + e.getMessage());
        }
    }

    private void listMembers() {
        ArrayList<Member> members = controller.getMemberArrayList();
        if (members.isEmpty()) {
            System.out.println("There are no members in the club.");
        } else {
            for (Member member : members) {
                String line = formatMember(member);
                // Konkurrencesvømmere får også deres discipliner vist
                if (member instanceof Competitive_swimmer swimmer) {
                    line += " | " + swimmer.getDisciplines();
                }
                System.out.println(line);
            }
        }
    }

    private void showAnnualFees() {
        ArrayList<Member> members = controller.getMemberArrayList();
        if (members.isEmpty()) {
            System.out.println("There are no members in the club.");
        } else {
            System.out.println("Annual membership fees");

            for (Member member : members) {
                int fee = member.calculateFee(LocalDate.now());

                System.out.println(member.getUUID() + " | " + member.getName() + " | " + fee + " kr.");
            }
        }
    }

    private void showExpectedIncome() {
        int expectedIncome = controller.calculateExpectedIncome();
        System.out.println("Expected annual membership income: " + expectedIncome + " kr.");
    }

    private void viewArrears() {
        int arrearsCount = 0;
        ArrayList<Member> members = controller.getMemberArrayList();
        for (Member member : members) {
            int amountOwed = member.getPayments().getTotalOwed();
            if (amountOwed > 0) {
                System.out.println(member.getUUID() + "_" + member.getName() + "_" + amountOwed + "kr");
                arrearsCount++;
            }

        }
        if (arrearsCount == 0) {
            System.out.println("No members have outstanding payments.");
        }
    }

    private void addTime() {
        System.out.println("Registering a new time...");
        for (Member m : controller.getMemberArrayList()) {
            if (m instanceof Competitive_swimmer) {
                System.out.println(m.getUUID() + " - " + m.getName());
            }
        }
        int uuid = awaitInputInt(scanner, "Swimmer UUID?");
        Discipline discipline = parseDiscipline(scanner);
        double time = awaitInputDouble(scanner, "Time in seconds (e.g. 32.45)?");
        LocalDate date = promptLocalDateFromString(1, "Enter the date of the time");

        if (!controller.swimmerExists(uuid)) {
            System.out.println("No competitive swimmer with that UUID");
        } else if (controller.addTime(uuid, discipline, time, date)) {
            System.out.println("New best time!");
        } else {
            System.out.println("the time was not better than " +
                    controller.getBestTime(uuid, discipline));
        }
        if (controller.addTime(uuid, discipline, time, date)) {
            System.out.println("Time registered");
        } else System.out.println("Time not registered (unknown UUID or not faster than current best time)");
    }

    private void registerCompetitionResult() {
        System.out.println("Registering a new competition result...");
        for (Member m : controller.getMemberArrayList()) {
            if (m instanceof Competitive_swimmer) {
                System.out.println(m.getUUID() + " - " + m.getName());
            }
        }

        int uuid = awaitInputInt(scanner, "Swimmer UUID?");
        if (!controller.isCompetitiveSwimmer(uuid)) {
            System.out.println("No competitive swimmer with that UUID");
            return;
        }
        String competitionName = awaitInput(scanner, "Competition name?");
        LocalDate date = promptLocalDateFromString(1, "Competition date");
        Discipline discipline = parseDiscipline(scanner);
        int placement = awaitInputInt(scanner, "Competition placement?");

        while (placement <= 0) {
            System.out.println("Placement must be a positive number!");
            placement = awaitInputInt(scanner, "Competition placement?");
        }
        double time = awaitInputDouble(scanner, "Time in seconds (e.g. 32.45)?");
        try {
            if (controller.addCompetitionResult(uuid, competitionName, date, discipline, placement, time)) {
                System.out.println("Competition result registered!");
            } else {
                System.out.println("No competitive swimmer with that UUID");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private void showResults() {
        System.out.println("Showing swimmer results...");

        boolean foundSwimmer = false;

        for (Member m : controller.getMemberArrayList()) {
            if (m instanceof Competitive_swimmer) {
                System.out.println(m.getUUID() + " - " + m.getName());
                foundSwimmer = true;
            }
        }

        if (!foundSwimmer) {
            System.out.println("No competitive swimmers registered");
            return;

        }
        int uuid = awaitInputInt(scanner, "Swimmer UUID");

        Competitive_swimmer swimmer = controller.getCompetitiveSwimmer(uuid);

        if (swimmer == null) {
            System.out.println("No competitive swimmer with that UUID");
            return;
        }
        System.out.println("Results for: " + swimmer.getName());
        System.out.println("\nBest training times:");

        boolean foundTrainingResult = false;

        for (Discipline discipline : swimmer.getDisciplines()) {
            BestTime bestTime = swimmer.getBestTime(discipline);

            if (bestTime != null) {
                System.out.println(discipline + " | " + bestTime.getTime() + " sec | " + bestTime.getDate());

                foundTrainingResult = true;
            }
        }

        if (!foundTrainingResult) {
            System.out.println("No training results registered");
        }

        System.out.println("\nCompetition results:");
        if (swimmer.getCompetitionResults().isEmpty()) {
            System.out.println("No competition results registered");
        }

        for (CompetitionResult result : swimmer.getCompetitionResults()) {
            System.out.println("------------------------");
            System.out.println("Competition: " + result.getCompetitionName());
            System.out.println("Date: " + result.getDate());
            System.out.println("Discipline: " + result.getDiscipline());
            System.out.println("Placement: " + result.getPlacement());
            System.out.println("Time: " + result.getTime() + " sec");
        }

    }


    private void registerPayment() {
        System.out.println("Registering a payment...");

        // 1. Vis medlemmer og hvad de skylder
        for (Member m : controller.getMemberArrayList()) {
            System.out.println(m.getUUID() + " - " + m.getName() + " - owes " + m.getPayments().getTotalOwed() + " kr.");
        }

        // 2. Spørg kassereren
        int uuid = awaitInputInt(scanner, "Input user ID");
        int amount = awaitInputInt(scanner, "Input payment amount");

        // 3. Kald controlleren og håndtér resultatet
        try {
            int surplus = controller.registerPayment(uuid, amount);
            // skriv en besked: betaling registreret
            // hvis surplus er større end 0: skriv hvor meget medlemmet skal have tilbage
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private void promptListTeams() {
        ArrayList<Team> teams = controller.getTeams();
        if (teams.isEmpty()) {
            System.out.println("There's no teams to display!");
            return;
        }
        while (true) {
            System.out.println("What teams do you want to see?");
            System.out.println("1. All teams");
            System.out.println("2. only Junior");
            System.out.println("3. only ");
            int result = awaitInputInt(scanner, "Input a choice as seen on the text above");
            result--;
            if (result < 0 || result > 2) {
                System.out.println("Not a valid choice, try again!");
                continue;
            }
            listTeams(teams, result);
            return;
        }
    }

    /**
     *
     * @param teams  the list of teams to go through
     * @param action 0 = all teams, 1 = junior only, 2 = senior only
     */

    private void listTeams(ArrayList<Team> teams, int action) {
        int i = 0;
        switch (action) {
            case 0 -> {
                for (Team team : teams) {
                    i++;
                    System.out.print(i + ". ");
                    formatTeam(team);
                }
            }
            case 1 -> {
                for (Team team : teams) {
                    if (team.isJunior()) {
                        i++;
                        System.out.print(i + ". ");
                        formatTeam(team);
                    }
                }
            }
            case 2 -> {
                for (Team team : teams) {
                    if (!team.isJunior()) {
                        i++;
                        System.out.print(i + ". ");
                        formatTeam(team);
                    }
                }
            }
        }
    }

    private void formatTeam(Team team) {
        if (team.getTeamName().isEmpty()) {
            System.out.println(team.getTeamNumber() + " | Trainer: " + team.getTeamTrainer().getName() + " | Team member(s): " + team.getAllTeamMembers().size() + " | Is a junior team: " + team.isJunior());
            return;
        }
        System.out.println(team.getTeamNumber() + " | Name: " + team.getTeamName() + "| Trainer: " + team.getTeamTrainer().getName() + " | Team member(s): " + team.getAllTeamMembers().size() + " | Is a junior team: " + team.isJunior());
    }

    private void showTop5() {
        Discipline discipline = parseDiscipline(scanner);
        ArrayList<Competitive_swimmer> top5 = controller.getDisciplineBestTime(discipline);

        if (top5.isEmpty()) {
            System.out.println("There are no times for this discipline");

        } else {
            for (int i = 0; i < top5.size(); i++) {

                Competitive_swimmer swimmer = top5.get(i);
                System.out.println("Nr. " + (i + 1) + " " + swimmer.getName() + " | " + swimmer.getBestTime(discipline).getTime() + " sec | ");
            }
        }
    }

    private ArrayList<Member> promptManyMembers() {
        ArrayList<Member> members = new ArrayList<>();
        while (true) {
            listMembers();
            int input = awaitInputInt(scanner, "enter the UUID of the user");
            if (input == 0) {
                break;
            }
            Member memberToAdd = controller.getMemberByUUID(input);
            if (memberToAdd == null) {
                System.out.println("Member of UUID:" + input + " was not found.");
                continue;
            }
            members.add(memberToAdd);
        }
        return members;
    }

    // Lets the user pick an existing trainer by id, or enter 0 to create a new one.
    private Trainer promptTrainer() {
        while (true) {
            for (Trainer trainer : controller.getTrainers()) {
                System.out.println(trainer.getId() + " | " + trainer.getName());
            }
            int id = awaitInputInt(scanner, "Enter the id of the trainer, or 0 to create a new trainer");
            if (id == 0) {
                while (true) {
                    String name = awaitInput(scanner, "Enter the name of the new trainer");
                    try {
                        return controller.createTrainer(name);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
            }
            Trainer trainer = controller.getTrainerById(id);
            if (trainer != null) {
                return trainer;
            }
            System.out.println("Trainer of id " + id + " was not found.");
        }
    }

    private void createTeam() {
        System.out.println("please enter the UUID of the user(s) to add to the team");
        ArrayList<Member> members = promptManyMembers();
        if (members.isEmpty()) {
            System.out.println("Team creation was cancelled.");
            return;
        }
        try {
            Trainer trainer = promptTrainer();
            boolean result = controller.createTeam("", members, trainer, Member_type.SENIOR);
            if (result) {
                System.out.println("Created the team");
            } else System.out.println("Couldn't create the team");

        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

    private void addSingleMemberToTeam() {
        Team teamToChange = promptTeamById();
        Member memberToAdd = promptSingleMember();
        boolean result = controller.addMemberToTeam(teamToChange, memberToAdd);
        if (result) {
            System.out.println(memberToAdd.getName() + " is added to the team.");
        } else System.out.println("Member could not be added to the team.");
    }

    private Team promptTeamById() {
        while (true) {
            listTeams(controller.getTeams(), 0);
            int input = awaitInputInt(scanner, "Enter the id of the team to change");
            Team team = controller.getTeamById(input);
            if (team == null) {
                System.out.println("Team not found!");
                continue;
            }
            return team;
        }
    }

    private Member promptSingleMember() {
        while (true) {
            listMembers();
            int input = awaitInputInt(scanner, "enter the UUID of the user to add to the team");

            Member memberToAdd = controller.getMemberByUUID(input);
            if (memberToAdd == null) {
                System.out.println("Member of UUID:" + input + " was not found.");
                continue;
            }
            return memberToAdd;
        }
    }

    private void showTrainers() {
        ArrayList<Trainer> trainers = controller.getTrainers();

        System.out.println("Showing all trainer(s)...");
        for (Trainer trainer : trainers) {
            formatTrainer(trainer);
        }
    }

    private void formatTrainer(Trainer trainer) {
        String name = trainer.getName();
        int id = trainer.getId();

        System.out.println(id + "|" + name);
    }

    public void printTextWithBorder(String text){
        String border = "";
        int length = text.length();

        for (int i = 0; i < length; i++){
            border += "-";
        }
        border = ("*-" + border + "-*");
        System.out.println(border);
        System.out.println("| " + text + " |");
        System.out.println(border);
    }
}
