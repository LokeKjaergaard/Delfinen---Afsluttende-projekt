package DomainModel;

import java.util.ArrayList;

public class Trainer {
    private final int id;
    private String name;
    private final ArrayList<Team> assignedTeams = new ArrayList<>();

    public Trainer(int id, String name) {
        this.id = id;
        setName(name);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Trainer name cannot be empty!");
        }
        this.name = name;
    }

    public void assignTeam(Team team) {
        if (assignedTeams.contains(team)) {
            return;
        }
        assignedTeams.add(team);
    }

    public boolean removeTeam(Team team) {
        return assignedTeams.remove(team);
    }
}
