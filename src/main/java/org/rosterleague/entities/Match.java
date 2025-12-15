package org.rosterleague.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "PERSISTENCE_ROSTER_MATCH")
public class Match {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id", nullable = false)
    private String id;

    @Column(name = "hosts_score", nullable = false)
    private Integer hostsScore;

    @Column(name = "guests_score", nullable = false)
    private Integer guestsScore;


    @ManyToOne(optional = false)
    @JoinColumn(name = "host_team_id", nullable = false)
    private Team hostTeam;

    @ManyToOne(optional = false)
    @JoinColumn(name = "guest_team_id", nullable = false)
    private Team guestTeam;

    @ManyToOne(optional = false)
    @JoinColumn(name = "league_id", nullable = false)
    private League league;

    public Match() {
    }

    public Match(String id, Integer hostsScore, Integer guestsScore, Team hostTeam, Team guestTeam, League league) {
        this.id = id;
        this.hostsScore = hostsScore;
        this.guestsScore = guestsScore;
        this.hostTeam = hostTeam;
        this.guestTeam = guestTeam;
        this.league = league;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Integer getHostsScore() {
        return hostsScore;
    }

    public void setHostsScore(Integer hostsScore) {
        this.hostsScore = hostsScore;
    }

    public Integer getGuestsScore() {
        return guestsScore;
    }

    public void setGuestsScore(Integer guestsScore) {
        this.guestsScore = guestsScore;
    }


    public Team getHostTeam() {
        return hostTeam;
    }

    public void setHostTeam(Team hostTeam) {
        this.hostTeam = hostTeam;
    }

    public Team getGuestTeam() {
        return guestTeam;
    }

    public void setGuestTeam(Team guestTeam) {
        this.guestTeam = guestTeam;
    }

    public League getLeague() {
        return league;
    }

    public void setLeague(League league) {
        this.league = league;
    }
}