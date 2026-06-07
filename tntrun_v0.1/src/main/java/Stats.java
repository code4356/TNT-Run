package plugins_mc.tntrun;

public class Stats {

    private int wins;
    private int gamesPlayed;
    private int eliminations;
    private int deaths;

    public int getWins() {
        return wins;
    }

    public void addWin() {
        wins++;
    }

    public int getGamesPlayed() {
        return gamesPlayed;
    }

    public void addGamePlayed() {
        gamesPlayed++;
    }

    public int getEliminations() {
        return eliminations;
    }

    public void addElimination() {
        eliminations++;
    }

    public int getDeaths() {
        return deaths;
    }

    public void addDeath() {
        deaths++;
    }private int survived;

public int getSurvived() {
    return survived;
}

public void addSurvived() {
    survived++;
}public void setWins(int wins) {
    this.wins = wins;
}

public void setDeaths(int deaths) {
    this.deaths = deaths;
}

public void setGamesPlayed(int gamesPlayed) {
    this.gamesPlayed = gamesPlayed;
}

public void setSurvived(int survived) {
    this.survived = survived;
}public double getWinRate() {

    if (gamesPlayed == 0) {
        return 0;
    }

    return (wins * 100.0) / gamesPlayed;
}
}