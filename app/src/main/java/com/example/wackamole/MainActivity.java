package com.example.wackamole;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

/**
 * MainActivity - the entry point of the Wack-A-Mole application.
 * Provides buttons to start the game or view the leaderboard.
 *
 * UML (Appendix D):
 *   MainActivity
 *   + onCreate(savedInstanceState: Bundle)
 *   + onClickPlay()
 *   + onClickLeaderboard()
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    /**
     * Handles the "Play Game" button click - launches GameActivity.
     * Called from android:onClick="onClickPlay" in activity_main.xml.
     */
    public void onClickPlay(View view) {
        Intent intent = new Intent(this, GameActivity.class);
        startActivity(intent);
    }

    /**
     * Handles the "Leaderboard" button click - launches LeaderboardActivity.
     * Called from android:onClick="onClickLeaderboard" in activity_main.xml.
     */
    public void onClickLeaderboard(View view) {
        Intent intent = new Intent(this, LeaderboardActivity.class);
        startActivity(intent);
    }
}
