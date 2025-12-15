/*
 * Copyright (c), Eclipse Foundation, Inc. and its licensors.
 *
 * All rights reserved.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Distribution License v1.0, which is available at
 * https://www.eclipse.org/org/documents/edl-v10.php
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */
package org.rosterleague.entities;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;

import jakarta.persistence.*;


@Entity
@Table(name = "PERSISTENCE_ROSTER_TEAM")
public class Team implements Serializable {
    @Serial
    private static final long serialVersionUID = 4797864229333271809L;
    private String id;
    private String name;
    private String city;
    private Collection<Player> players;
    private League league;

    private Collection<Match> homeMatches = new ArrayList<>();
    private Collection<Match> awayMatches = new ArrayList<>();

    /** Creates a new instance of Team */
    public Team() {
    }
    
    public Team(String id, String name, String city) {
        this.id = id;
        this.name = name;
        this.city = city;
    }

    @Id
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @ManyToMany
    @JoinTable(
        name="PERSISTENCE_ROSTER_TEAM_PLAYER",
        joinColumns=
            @JoinColumn(name="TEAM_ID", referencedColumnName="ID"),
        inverseJoinColumns=
            @JoinColumn(name="PLAYER_ID", referencedColumnName="ID")
    )
    public Collection<Player> getPlayers() {
        return players;
    }

    public void setPlayers(Collection<Player> players) {
        this.players = players;
    }

    @ManyToOne public League getLeague() {
        return league;
    }

    public void setLeague(League league) {
        this.league = league;
    }

    @OneToMany(mappedBy = "hostTeam", orphanRemoval = true)
    public Collection<Match> getHomeMatches() {
        return homeMatches;
    }

    public void setHomeMatches(Collection<Match> matches) {
        this.homeMatches = matches;
    }

    @OneToMany(mappedBy = "guestTeam", orphanRemoval = true)
    public Collection<Match> getAwayMatches() {
        return awayMatches;
    }

    public void setAwayMatches(Collection<Match> matches) {
        this.awayMatches = matches;
    }
    
    public void addPlayer(Player player) {
        this.getPlayers().add(player);
    }
    
    public void dropPlayer(Player player) {
        this.getPlayers().remove(player);
    }

    public void addHomeMatch(Match match) {
        this.getHomeMatches().add(match);
    }

    public void dropHomeMatch(Match match) {
        this.getHomeMatches().remove(match);
    }

    public void addAwayMatch(Match match) {
        this.getAwayMatches().add(match);
    }

    public void dropAwayMatch(Match match) {
        this.getAwayMatches().remove(match);
    }
}
