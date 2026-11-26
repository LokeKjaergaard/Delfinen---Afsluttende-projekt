package Users;

import java.util.HashMap;
import java.util.Map;

import Activities.Discipline;

import java.time.LocalDate;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Competitive_swimmer extends Member {


    private Map<Discipline, BestTime> disciplineBestime = new HashMap<>();
    private ArrayList<CompetitionResult> competitionResults = new ArrayList<>();

    private List<Discipline> disciplines;

    public Competitive_swimmer(String name, LocalDate dateOfBirth, ActivityType activityType,
                               int UUID, List<Discipline> disciplines) {
        super(name, dateOfBirth, activityType, UUID);
    }

    public void addTime(Discipline discipline, BestTime time) {
        disciplineBestime.put(discipline, time); // gem

        if (disciplines == null || disciplines.isEmpty()) {
            throw new IllegalArgumentException("A competitive swimmer must have at least one discipline");
        }
        this.disciplines = disciplines;
    }

    public List<Discipline> getDisciplines() {
        return disciplines;
    }
    public BestTime getBestTime(Discipline discipline) {
        return disciplineBestime.get(discipline); // hent (null hvis ingen)
    }

    //Saves a new training time if it is better than the swimmers current best time.
    public boolean registerTrainingTime(Discipline discipline, LocalDate date, double time) {
        BestTime currentBestTime = getBestTime(discipline);
        if (currentBestTime == null) {
            BestTime newBestTime = new BestTime(time, date);
            addTime(discipline, newBestTime);
            return true;
        } else {
            double oldTime = currentBestTime.getBestTime(discipline);
            if (time < oldTime) {
                BestTime newBestTime = new BestTime(time, date);
                addTime(discipline, newBestTime);
                return true;
            } else {
                return false;
            }
        }
    public void addCompetitionResult(CompetitionResult result) {
        competitionResults.add(result);
    }

    public ArrayList<CompetitionResult> getCompetitionResults() {
        return competitionResults;
    }
    }

    public void addTime(Discipline discipline, BestTime newTime) {
        BestTime current = disciplineBestime.get(discipline); // den tid der er gemt nu (eller null)

        // Gem kun hvis der ikke er en tid endnu, ELLER hvis den nye er hurtigere
        if (current == null || newTime.getBestTime() < current.getBestTime()) {
            disciplineBestime.put(discipline, newTime);
        }
    }
}
}



