package com.example.soccerapp.data;

import com.example.soccerapp.model.Team;
import com.example.soccerapp.model.Player;
import com.example.soccerapp.model.Match;

import java.util.ArrayList;
import java.util.List;

public class DataProvider {

    // Teams
    public List<Team> createSampleTeams() {
        List<Team> teams = new ArrayList<>();


        teams.add(new Team("1", "FC Barcelona", "Spain", "La Liga"));
        teams.add(new Team("2", "Manchester United", "England", "Premier League"));
        teams.add(new Team("3", "Bayern Munich", "Germany", "Bundesliga"));
        teams.add(new Team("4", "Juventus", "Italy", "Serie A"));
        teams.add(new Team("5", "FC Porto", "Portugal", "Liga Portugal"));
        teams.add(new Team("6", "Real Madrid", "Spain", "La Liga"));
        teams.add(new Team("7", "AC Milan", "Italy", "Serie A"));
        teams.add(new Team("8", "Arsenal", "England", "Premier League"));

        return teams;
    }

    // Players
    public List<Player> createSamplePlayers() {
        List<Player> players = new ArrayList<>();

        players.add(new Player("1", "Messi", "Forward", "FC Barcelona"));
        players.add(new Player("2", "Ronaldo", "Forward", "Manchester United"));
        players.add(new Player("3", "Kimmich", "Midfielder", "Bayern Munich"));

        return players;
    }

    // Matches
    public List<Match> createSampleMatches() {
        List<Match> matches = new ArrayList<>();

        matches.add(new Match("1", "FC Barcelona", "Real Madrid", "2-1"));
        matches.add(new Match("2", "Bayern Munich", "Dortmund", "3-0"));

        return matches;
    }
}