package org.rosterleague.common;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;

public class RankingEntryDetails implements Serializable {
    private final String teamId;
    private final String teamName;
    private final int totalPoints;
    Collection<PlayerDetails> players;


    public RankingEntryDetails(String teamId, String teamName, int totalPoints, Collection<PlayerDetails> players) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.totalPoints = totalPoints;
        this.players = players;
    }

    public String getTeamId() {
        return teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public int getTotalPoints() {
        return totalPoints;
    }

    public Collection<PlayerDetails> getPlayers() {
        return players;
    }

    @Override
    public String toString() {
        String playersString = "";
        for (PlayerDetails player : players) {
            playersString += player.getName() + " (" + Arrays.stream(player.getPosition().split(" ")).map(word -> word.substring(0,3).toUpperCase()).reduce("", String::concat) + "), ";
        }
        playersString = playersString.substring(0, playersString.length() - 2);
        return teamId + " " + teamName + ":\t" + totalPoints + " pts.\t" + playersString;
    }
}
