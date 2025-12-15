package org.rosterleague.common;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

/**
 * DTO for {@link org.rosterleague.entities.Match}
 */
public class MatchDetails implements Serializable {
    @Serial
    private static final long serialVersionUID = -1653618941013514318L;
    private final String id;
    private final Integer hostsScore;
    private final Integer guestsScore;
    private final String hostTeamId;
    private final String guestTeamId;
    private final String leagueId;
    private String hostTeamName;
    private String guestTeamName;

    public MatchDetails(String id, Integer hostsScore, Integer guestsScore, String hostTeamId, String guestTeamId, String leagueId) {
        this.id = id;
        this.hostsScore = hostsScore;
        this.guestsScore = guestsScore;
        this.hostTeamId = hostTeamId;
        this.guestTeamId = guestTeamId;
        this.leagueId = leagueId;
    }

    public MatchDetails(String id, Integer hostsScore, Integer guestsScore, String hostTeamId, String guestTeamId, String leagueId, String hostTeamName, String guestTeamName) {
        this.id = id;
        this.hostsScore = hostsScore;
        this.guestsScore = guestsScore;
        this.hostTeamId = hostTeamId;
        this.guestTeamId = guestTeamId;
        this.leagueId = leagueId;
        this.hostTeamName = hostTeamName;
        this.guestTeamName = guestTeamName;
    }

    public String getId() {
        return id;
    }

    public Integer getHostsScore() {
        return hostsScore;
    }

    public Integer getGuestsScore() {
        return guestsScore;
    }

    public String getHostTeamId() {
        return hostTeamId;
    }

    public String getGuestTeamId() {
        return guestTeamId;
    }

    public String getLeagueId() {
        return leagueId;
    }

    public void setHostTeamName(String hostTeamName) {
        this.hostTeamName = hostTeamName;
    }

    public String getHostTeamName() {
        return hostTeamName;
    }

    public void setGuestTeamName(String guestTeamName) {
        this.guestTeamName = guestTeamName;
    }

    public String getGuestTeamName() {
        return guestTeamName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MatchDetails entity = (MatchDetails) o;
        return Objects.equals(this.id, entity.id) &&
                Objects.equals(this.hostsScore, entity.hostsScore) &&
                Objects.equals(this.guestsScore, entity.guestsScore) &&
                Objects.equals(this.hostTeamId, entity.hostTeamId) &&
                Objects.equals(this.guestTeamId, entity.guestTeamId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, hostsScore, guestsScore, hostTeamId, guestTeamId);
    }

    @Override
    public String toString() {
        return  id + " (" + hostTeamId + ") " + hostTeamName + " " +
                hostsScore + " : " + guestsScore + " " +
                guestTeamName + " (" + guestTeamId + ")";
    }
}