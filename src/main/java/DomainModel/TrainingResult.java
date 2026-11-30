package DomainModel;

import Activities.Discipline;

import java.time.LocalDate;

public class TrainingResult {
    private Discipline discipline;
    private double time;
    private LocalDate date;

    public TrainingResult(Discipline discipline, double time, LocalDate date) {
        this.discipline = discipline;
        this.time = time;
        this.date = date;

    }

    public LocalDate getDate() {
        return date;
    }

    public double getTime() {
        return time;
    }

    public Discipline getDiscipline() {
        return discipline;
    }
}