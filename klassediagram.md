# Designklassediagram – Svømmeklubben Delfinen

```mermaid
classDiagram
    direction TB

    class Member {
        -String name
        -LocalDate dateOfBirth
        -int UUID
        -ActivityType activityType
        -Team assignedTeam
        -Payments payments
        -int PASSIVE_FEE$
        -int JUNIOR_FEE$
        -int SENIOR_FEE$
        -int SENIOR_DISCOUNT_FEE$
        +Member(String name, LocalDate dateOfBirth, ActivityType activityType, int UUID)
        +getName() String
        +getDateOfBirth() LocalDate
        +getUUID() int
        +getActivityType() ActivityType
        +getAge(LocalDate referenceDate) int
        +getMemberType(LocalDate date) Member_type
        +getPayments() Payments
        +getAssignedTeam() Team
        +calculateFee(LocalDate referenceDate) int
        +setName(String name) void
        +setDateOfBirth(LocalDate dateOfBirth) void
        +setActivityType(ActivityType activityType) void
        +setAssignedTeam(Team assignedTeam) void
    }
    class Competitive_swimmer {
        -Map disciplineBestTime
        -ArrayList~CompetitionResult~ competitionResults
        -List~Discipline~ disciplines
        +Competitive_swimmer(String name, LocalDate dateOfBirth, ActivityType activityType, int UUID, List~Discipline~ disciplines)
        +getDisciplines() List~Discipline~
        +getBestTime(Discipline discipline) BestTime
        +registerTrainingTime(Discipline discipline, LocalDate date, double time) boolean
        +addCompetitionResult(CompetitionResult result) void
        +getCompetitionResults() ArrayList~CompetitionResult~
        +addTime(Discipline discipline, BestTime newTime) void
    }
    
    class BestTime {
        -double bestTime
        -LocalDate date
        +BestTime(double bestTime, LocalDate date)
        +getTime() double
        +setDate() LocalDate
        +getDate() LocalDate
    }
    
    class CompetitionResult {
        -String competitionName
        -LocalDate date
        -Discipline discipline
        -int placement
        -double time
        +CompetitionResult(String competitionName, LocalDate date, Discipline discipline, int placement, double time)
        +getCompetitionName() String
        +getDate() LocalDate
        +getDiscipline() Discipline
        +getPlacement() int
        +getTime() double
    }
    
    class TrainingResult {
        -Discipline discipline
        -double time
        -LocalDate date
        +TrainingResult(Discipline discipline, double time, LocalDate date)
        +getDate() LocalDate
        +getTime() double
        +getDiscipline() Discipline
    }
    
    class Team {
        -int teamNumber
        -String teamName
        -Trainer trainer
        -ArrayList~Member~ members
        -Member_type memberType
        -ArrayList~Discipline~ disciplines
        -boolean isJunior
        +Team(int teamNumber, String teamName, ArrayList~Member~ members, Trainer trainer, Member_type memberType)
        +getTeamNumber() int
        +getTeamTrainer() Trainer
        +getAllTeamMembers() ArrayList~Member~
        +getTeamMemberType() Member_type
        +getTeamDisciplines() ArrayList~Discipline~
        +getTeamName() String
        +isJunior() boolean
        +setTeamNumber(int teamNumber) void
        +setTeamTrainer(Trainer trainer) void
        -setTeamMembers(ArrayList~Member~ members) void
        +setDisciplines(ArrayList~Discipline~ disciplines) void
        +setMemberType(Member_type memberType) void
        +setTeamName(String teamName) void
        +addMember(Member member) boolean
        +removeMember(Member member) boolean
    }

    class Trainer {
        -int id
        -String name
        -ArrayList~Team~ assignedTeams
        +Trainer(int id, String name)
        +getId() int
        +getName() String
        +setName(String name) void
        +assignTeam(Team team) void
        +removeTeam(Team team) boolean
    }

    class ClubManager {
        -ArrayList~Member~ memberArrayList
        -ArrayList~Integer~ UUIDArrayList
        -ArrayList~Team~ teams
        -ArrayList~Trainer~ trainers
        -int nextTeamNum
        -int nextTrainerId
        +getCompetitiveSwimmers() ArrayList~Member~
        +getMemberArrayList() ArrayList~Member~
        +calculateExpectedIncome() int
        +getMembersInArrears() ArrayList~Member~
        +createMember(String name, LocalDate dateOfBirth, ActivityType activityType, List~Discipline~ disciplines) boolean
        +loadMember(Member member) boolean
        +deleteMember(Member member) boolean
        -generateNextUUID() int
        +findMemberByUUID(int uuid) Member
        +getTeams() ArrayList~Team~
        +findMemberByName(String name) Member
        +getTeamByNum(int number) Team
        +getTrainers() ArrayList~Trainer~
        +getTrainerById(int id) Trainer
        +createTrainer(String name) Trainer
        +syncNextTrainerId() void
        +createTeam(String teamName, ArrayList~Member~ members, Trainer trainer, Member_type memberType) boolean
        +syncNextTeamNum() void
        +deleteTeam(Team team) boolean
        +getAllMembersByMemberType(boolean isJuniorTeam) ArrayList~Member~
        +getSingleTeamById(int id) Team
        +getTop5(Discipline discipline) ArrayList~Competitive_swimmer~
        -bubbleSort(ArrayList~Competitive_swimmer~ swimmerWithTimes, Discipline discipline) void
    }

    class Controller {
        -FileHandler fileHandler
        -ClubManager clubManager
        -boolean changed
        +loadAll() void
        +getMemberArrayList() ArrayList~Member~
        +calculateExpectedIncome() int
        +saveData() boolean
        +createMember(String name, LocalDate dateOfBirth, ActivityType activityType, List~Discipline~ disciplines) boolean
        +deleteMember(Member member) boolean
        +addTime(int uuid, Discipline discipline, double time, LocalDate date) boolean
        +swimmerExists(int uuid) boolean
        +getBestTime(int uuid, Discipline discipline) double
        +isCompetitiveSwimmer(int uuid) boolean
        +getCompetitiveSwimmer(int uuid) Competitive_swimmer
        +addCompetitionResult(int uuid, String competitionName, LocalDate date, Discipline discipline, int placement, double time) boolean
        +getTeams() ArrayList~Team~
        +getTrainers() ArrayList~Trainer~
        +getTrainerById(int id) Trainer
        +createTrainer(String name) Trainer
        +createTeam(String teamName, ArrayList~Member~ members, Trainer trainer, Member_type memberType) boolean
        +registerPayment(int uuid, int paymentAmount) int
        +getMemberByUUID(int uuid) Member
        +addMemberToTeam(Team team, Member member) boolean
        +removeMemberFromTeam(Team team, Member member) boolean
        +getTeamById(int id) Team
        +getDisciplineBestTime(Discipline discipline) ArrayList~Competitive_swimmer~
    }

    class Payments {
        -ArrayList~YearlyPayment~ missingPayments
        -int MAX_PAYMENT$
        +addMissingPayment(int year, int amountOwed) void
        +getMissingPayments() ArrayList~YearlyPayment~
        +clearMissingPayments() void
        +getTotalOwed() int
        +isPaid() boolean
        +registerPayment(int paymentAmount) int
    }

    class YearlyPayment {
        -int year
        -int amountOwed
        +YearlyPayment(int year, int amountOwed)
        +getYear() int
        +getAmountOwed() int
        +payDebt(int amount) void
    }

    class ActivityType {
        <<enumeration>>
        PASSIVE
        EXERCISER
        COMPETITIVE
    }

    class Member_type {
        <<enumeration>>
        JUNIOR
        SENIOR
    }

    class Discipline {
        <<enumeration>>
        BUTTERFLY
        CRAWL
        BACKSTROKE
        BREASTSTROKE
    }

    class MemberSort {
        <<enumeration>>
        UUID
        NAME
        TEAM
        ACTIVITY
        DISCIPLINE
        AGE
    }

    class TeamSorts {
        <<enumeration>>
        NUMBER
        TRAINER
        NAME
        SIZE
        DISCIPLINE
    }

    class MemberActivityTypeComparator {
        +compare(Member member1, Member member2) int
    }

    class MemberAgeComparator {
        +compare(Member member1, Member member2) int
    }

    class MemberNameComparator {
        +compare(Member member1, Member member2) int
    }

    class MemberTeamIDComparator {
        +compare(Member member1, Member member2) int
    }

    class MemberUUIDComparator {
        +compare(Member member1, Member member2) int
    }

    class FileHandler {
        -String HEADER
        -String TRAINING_HEADER
        -String COMPETITION_HEADER
        -String PAYMENT_HEADER
        -String TEAMS_HEADER
        -String TRAINERS_HEADER
        -String trainerFile
        -String teamFile
        -String memberFile
        -String paymentsFile
        -String trainingFile
        -String competitionFile
        -int skippedLineCount
        +saveMembers(List~Member~ members) void
        +saveTrainingResults(List~Member~ members) void
        +saveTrainers(List~Trainer~ trainers) void
        +loadTrainers(List~Trainer~ outTrainers) void
        +saveTeams(ArrayList~Team~ teams) void
        +saveCompetitionResults(List~Member~ members) void
        +savePayments(List~Member~ members) void
        +loadTrainingResults(List~Member~ members) void
        +loadCompetitionResults(List~Member~ members) void
        +loadPayments(List~Member~ members) void
        +loadMembers() ArrayList~Member~
        +parseTeam(String line, Controller controller) Team
        -toCsvTeam(Team team) String
        -parseTeamMembersFromTeam(Team team) String
        -parseDisciplineFromTeam(Team team) String
        +loadTeams(ArrayList~Team~ outTeamList, Controller controller) void
    }

    class UserInterface {
        -Scanner scanner
        -Controller controller
        +startUI() void
        -exitMsg() void
        -printHelp() void
        -parseActivityType() ActivityType
        +promptLocalDateFromString(int action, String text) LocalDate
        -promptMemberName() String
        +formatMember(Member member) String
        -awaitInput(Scanner scanner, String text) String$
        -awaitInputInt(Scanner scanner, String text) int$
        -awaitInputBool(Scanner scanner, String text) boolean$
        -parseDiscipline(Scanner scanner) Discipline
        -parseDisciplines() List~Discipline~
        -awaitInputDouble(Scanner scanner, String text) double$
        -createMember() void
        -listMembers() void
        -showAnnualFees() void
        -showExpectedIncome() void
        -viewArrears() void
        -addTime() void
        -registerCompetitionResult() void
        -showResults() void
        -registerPayment() void
        -promptListTeams() void
        -listTeams(ArrayList~Team~ teams, int action) void
        -formatTeam(Team team) void
        -showTop5() void
        -promptManyMembers() ArrayList~Member~
        -promptTrainer() Trainer
        -createTeam() void
        -addSingleMemberToTeam() void
        -promptTeamById() Team
        -promptSingleMember() Member
        -showTrainers() void
        -formatTrainer(Trainer trainer) void
        +printTextWithBorder(String text) void
    }

    class Main {
        +main(String[] args) void$
    }

    class Comparator~Member~ {
        <<interface>>
        +compare(Member member1, Member member2) int
    }
    
    
    
    
    

    Member <|-- Competitive_swimmer
    Member "1" *-- "1" Payments
    Payments "1" *-- "0..*" YearlyPayment
    Competitive_swimmer "1" *-- "0..*" BestTime
    Competitive_swimmer "1" *-- "0..*" CompetitionResult
    
    ClubManager "1" o-- "0..*" Member
    ClubManager "1" o-- "0..*" Team
    ClubManager "1" o-- "0..*" Trainer
    UserInterface "1" *-- "1" Controller
    Controller "1" *-- "1" ClubManager
    Controller "1" *-- "1" FileHandler

    Team "0..1" -- "0..*" Member
    Trainer "1" -- "0..*" Team
    Member --> ActivityType
    Team --> Member_type
    Team --> Discipline
    Competitive_swimmer --> Discipline
    CompetitionResult --> Discipline
    TrainingResult --> Discipline
    
    Main ..> UserInterface
    FileHandler ..> Controller
    FileHandler ..> Member
    FileHandler ..> Competitive_swimmer
    FileHandler ..> BestTime
    FileHandler ..> CompetitionResult
    FileHandler ..> YearlyPayment
    FileHandler ..> Team
    FileHandler ..> Trainer
    FileHandler ..> ActivityType
    FileHandler ..> Member_type
    FileHandler ..> Discipline
    Member ..> Member_type
    UserInterface ..> Member
    UserInterface ..> Team
    UserInterface ..> Trainer
    UserInterface ..> Competitive_swimmer
    UserInterface ..> CompetitionResult
    UserInterface ..> BestTime
    UserInterface ..> ActivityType
    UserInterface ..> Discipline
    UserInterface ..> Member_type

    Comparator <|.. MemberActivityTypeComparator
    Comparator <|.. MemberAgeComparator
    Comparator <|.. MemberNameComparator
    Comparator <|.. MemberTeamIDComparator
    Comparator <|.. MemberUUIDComparator
    
    MemberActivityTypeComparator ..> Member
    MemberAgeComparator ..> Member
    MemberNameComparator ..> Member
    MemberTeamIDComparator ..> Member
    MemberUUIDComparator ..> Member
    
    Controller ..> Member
    Controller ..> Competitive_swimmer
    Controller ..> CompetitionResult
    Controller ..> Team
    Controller ..> Trainer
    Controller ..> ActivityType
    Controller ..> Member_type
    Controller ..> Discipline
    
    ClubManager ..> Competitive_swimmer
    ClubManager ..> ActivityType
    ClubManager ..> Member_type
    ClubManager ..> Discipline
```