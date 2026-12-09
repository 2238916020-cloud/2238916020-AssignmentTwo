package com.example.wackamole;

import android.graphics.drawable.Drawable;

/**
 * Player - value object holding a player's name, avatar and score.
 *
 * UML (Appendix D):
 *   Player
 *   - playerName: String
 *   - playerAvatar: Drawable
 *   - playerScore: int
 *   + Player(name, avatar, score)
 *   + getPlayerName(): String
 *   + getPlayerAvatar(): Drawable
 *   + getPlayerScore(): int
 */
public class Player {

    private final String playerName;
    private final Drawable playerAvatar;
    private final int playerScore;

    public Player(String name, Drawable avatar, int score) {
        this.playerName = name;
        this.playerAvatar = avatar;
        this.playerScore = score;
    }

    public String getPlayerName() {
        return playerName;
    }

    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    public int getPlayerScore() {
        return playerScore;
    }
}
