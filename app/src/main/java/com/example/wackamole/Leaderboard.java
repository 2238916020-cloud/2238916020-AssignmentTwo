package com.example.wackamole;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Leaderboard - implemented as a Singleton (the design pattern required by
 * the assignment). A single shared instance keeps the top-5 players in memory
 * as the user moves between GameActivity, PlayerActivity and LeaderboardActivity.
 *
 * UML (Appendix D):
 *   Leaderboard
 *   - leaderboardInstance: Leaderboard
 *   - leaderboard: ArrayList<Player>
 *   - MAX_LEADERBOARD_SIZE: int
 *   + Leaderboard()
 *   + getInstance(): Leaderboard
 *   + updateLeaderboard(newPlayer: Player)
 *   + getLeaderboard(): ArrayList<Player>
 */
public class Leaderboard {

    private static final int MAX_LEADERBOARD_SIZE = 5;

    private static Leaderboard leaderboardInstance;

    private final ArrayList<Player> leaderboard;

    /**
     * Private constructor - prevents external instantiation.
     * Part of the Singleton design pattern.
     */
    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    /**
     * Returns the single shared Leaderboard instance, creating it on first use
     * (lazy initialisation).
     */
    public static synchronized Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    /**
     * Adds a player's score to the leaderboard, keeps it sorted by descending
     * score, and trims the list to the top 5 entries.
     */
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

    /** @return the current list of top players (highest score first) */
    public ArrayList<Player> getLeaderboard() {
        return leaderboard;
    }
}
