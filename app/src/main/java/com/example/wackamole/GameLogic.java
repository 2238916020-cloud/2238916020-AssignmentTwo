package com.example.wackamole;

import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * GameLogic - owns all rules and state of a single 30-second round.
 * It uses a Handler for the repeating mole loop and a CountDownTimer for the
 * fixed game duration, as demonstrated in Appendix E (Helpful Code Snippets).
 *
 * UML (Appendix D):
 *   GameLogic
 *   - MOLE_DISPLAY_TIME: long
 *   - GAME_DURATION: long
 *   - currentScore: int
 *   - timeRemaining: int
 *   - currentMoleIndex: int
 *   - moleHandler: Handler
 *   - moleRunnable: Runnable
 *   - gameTimer: CountDownTimer
 *   - random: Random
 *   - moles: ArrayList<Mole>
 *   - scoreTextView: TextView
 *   - timerTextView: TextView
 *   - isGameRunning: boolean
 *   - context: Context
 *   + GameLogic(context:Context, moleViews:ArrayList<ImageView>, scoreText:TextView, timerText:TextView)
 *   + startGame()
 *   + startTimer()
 *   + startMoleLoop()
 *   + stopMoleLoop()
 *   - showMole(index:int)
 *   - hideMole()
 *   - updateScoreText()
 */
public class GameLogic {

    /** How long a mole stays visible before it disappears (ms). */
    private static final long MOLE_DISPLAY_TIME = 1000;
    /** Total length of one round (ms). */
    private static final long GAME_DURATION = 30000;

    private int currentScore = 0;
    private int timeRemaining = 0;
    private int currentMoleIndex = -1;

    private final Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;

    private final Random random;
    private final ArrayList<Mole> moles;

    private final TextView scoreTextView;
    private final TextView timerTextView;

    private boolean isGameRunning = false;
    private final Context context;

    /**
     * Builds the game model from the nine ImageView holes in GameActivity.
     * Each hole gets a click listener; tapping a visible mole scores a point.
     */
    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;
        this.moleHandler = new Handler(context.getMainLooper());
        this.random = new Random();
        this.moles = new ArrayList<>();

        // Wrap each ImageView in a Mole object and attach its tap handler.
        for (int i = 0; i < moleViews.size(); i++) {
            final Mole mole = new Mole(i, moleViews.get(i));
            moles.add(mole);
            moleViews.get(i).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    onMoleTapped(mole);
                }
            });
        }
    }

    /** Starts a fresh round: resets counters, timer and mole loop. */
    public void startGame() {
        currentScore = 0;
        currentMoleIndex = -1;
        isGameRunning = true;
        updateScoreText();
        startTimer();
        startMoleLoop();
    }

    /** 30-second CountDownTimer that ticks every second (Appendix E snippet 2). */
    public void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) (millisUntilFinished / 1000);
                timerTextView.setText("Timer: " + timeRemaining);
            }

            @Override
            public void onFinish() {
                timerTextView.setText("Timer: 0");
                endGame();
            }
        }.start();
    }

    /**
     * Repeating task: hides the previous mole, picks a new random hole and
     * schedules itself again after MOLE_DISPLAY_TIME (Appendix E snippet 1).
     */
    public void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) {
                    return;
                }
                hideMole();
                int next = random.nextInt(moles.size());
                // Avoid showing the mole in the same hole twice in a row.
                if (next == currentMoleIndex && moles.size() > 1) {
                    next = (next + 1) % moles.size();
                }
                showMole(next);
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
        moleHandler.post(moleRunnable);
    }

    /** Stops the repeating mole task and removes queued callbacks. */
    public void stopMoleLoop() {
        if (moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }
        isGameRunning = false;
    }

    /** Displays the mole (and mole-hole background) at the given grid index. */
    private void showMole(int index) {
        hideMole();
        currentMoleIndex = index;
        Mole mole = moles.get(index);
        mole.getImageView().setImageResource(R.drawable.img_with_mole);
        mole.setVisible(true);
    }

    /** Removes the visible mole from its hole, if any. */
    private void hideMole() {
        if (currentMoleIndex >= 0 && currentMoleIndex < moles.size()) {
            Mole mole = moles.get(currentMoleIndex);
            mole.getImageView().setImageResource(R.drawable.img_without_mole);
            mole.setVisible(false);
            currentMoleIndex = -1;
        }
    }

    /** Called when a hole is tapped: scores only if a mole is currently up. */
    private void onMoleTapped(Mole mole) {
        if (isGameRunning && mole.isVisible()) {
            currentScore++;
            updateScoreText();
            // Use the coloured mole matching the avatar theme for feedback.
            mole.getImageView().setImageResource(R.drawable.img_orange_mole);
            moleHandler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    hideMole();
                }
            }, 200);
        }
    }

    /** Refreshes the score TextView from the current score. */
    private void updateScoreText() {
        scoreTextView.setText("Score: " + currentScore);
    }

    /** Cleans up and moves to PlayerActivity with the final score. */
    private void endGame() {
        stopMoleLoop();
        hideMole();
        Intent intent = new Intent(context, PlayerActivity.class);
        intent.putExtra("finalScore", currentScore);
        context.startActivity(intent);
    }
}
