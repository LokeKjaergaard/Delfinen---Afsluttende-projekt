package DomainModel;


import Activities.Discipline;


import java.time.LocalDate;

public class BestTime {

    private double bestTime;
    private LocalDate date;


    public BestTime(double bestTime, LocalDate date) {
        this.bestTime = bestTime;
        this.date = date;

    }

    public double getTime() {return bestTime;}


    public LocalDate setDate() {

        return date;
    }
    public LocalDate getDate() {
        return date;
    }



}
