package com.example.wackamole;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/** Displays the top five scores from the Leaderboard. */
public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        ArrayList<Player> players = Leaderboard.getInstance().getLeaderboard();

        for (int i = 0; i < 5; i++) {
            int avatarId = getResources().getIdentifier(
                    "iv_leaderboard_avatar" + (i + 1), "id", getPackageName());
            int nameId = getResources().getIdentifier(
                    "tv_leaderboard_name" + (i + 1), "id", getPackageName());
            int scoreId = getResources().getIdentifier(
                    "tv_leaderboard_score" + (i + 1), "id", getPackageName());

            ImageView avatarView = (ImageView) findViewById(avatarId);
            TextView nameView = (TextView) findViewById(nameId);
            TextView scoreView = (TextView) findViewById(scoreId);

            if (i < players.size()) {
                Player player = players.get(i);
                avatarView.setImageDrawable(player.getPlayerAvatar());
                nameView.setText(player.getPlayerName() + " scored:");
                scoreView.setText(String.valueOf(player.getPlayerScore()));
            } else {
                avatarView.setImageDrawable(null);
                nameView.setText("");
                scoreView.setText("");
            }
        }
    }
}
