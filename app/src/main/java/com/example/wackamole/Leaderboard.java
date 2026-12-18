package com.example.wackamole;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Singleton holding the top five players in memory so scores survive
 * navigation between activities.
 */
public class Leaderboard {

    private static final int MAX_LEADERBOARD_SIZE = 5;

    private static Leaderboard leaderboardInstance;

    private final ArrayList<Player> leaderboard;

    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    public static synchronized Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);
        Collections.sort(leaderboard, new Comparator<Player>() {
            @Override
            public int compare(Player a, Player b) {
                return Integer.compare(b.getPlayerScore(), a.getPlayerScore());
            }
        });
        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    public ArrayList<Player> getLeaderboard() {
        return leaderboard;
    }
}
