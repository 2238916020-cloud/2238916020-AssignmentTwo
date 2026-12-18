package com.example.wackamole;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/** Hosts the 3x3 mole grid and delegates the round rules to GameLogic. */
public class GameActivity extends AppCompatActivity {

    private GameLogic gameLogic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        ArrayList<ImageView> moleViews = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            String idName = String.format("iv_without_mole_%02d", i);
            int resId = getResources().getIdentifier(idName, "id", getPackageName());
            moleViews.add((ImageView) findViewById(resId));
        }

        TextView scoreText = (TextView) findViewById(R.id.tv_score_text);
        TextView timerText = (TextView) findViewById(R.id.tv_timer_text);

        gameLogic = new GameLogic(this, moleViews, scoreText, timerText);
        gameLogic.startGame();
    }

    @Override
    protected void onDestroy() {
        if (gameLogic != null) {
            gameLogic.stopMoleLoop();
        }
        super.onDestroy();
    }
}
