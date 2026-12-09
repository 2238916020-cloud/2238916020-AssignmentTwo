package com.example.wackamole;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

/**
 * PlayerActivity - collects the player's name and chosen avatar colour after
 * a round finishes, then stores the result in the shared Leaderboard.
 *
 * UML (Appendix D):
 *   PlayerActivity
 *   - tv_playerscore : TextView
 *   - et_playername : EditText
 *   - rg_avatar : RadioGroup
 *   - finalScore : int
 *   - leaderboardInstance : Leaderboard
 *   + onCreate(savedInstanceState: Bundle)
 *   + onclickSubmit(view: View)
 */
public class PlayerActivity extends AppCompatActivity {

    private TextView tvPlayerScore;
    private EditText etPlayerName;
    private RadioGroup rgAvatar;

    private int finalScore = 0;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tvPlayerScore = (TextView) findViewById(R.id.tv_playerscore);
        etPlayerName = (EditText) findViewById(R.id.et_playername);
        rgAvatar = (RadioGroup) findViewById(R.id.rg_avatar);

        leaderboardInstance = Leaderboard.getInstance();

        // Read the score passed from GameLogic.
        finalScore = getIntent().getIntExtra("finalScore", 0);
        tvPlayerScore.setText("Score: " + finalScore);
    }

    /**
     * Handles the "Submit" button click (android:onClick="onclickSubmit").
     * Builds a Player from the entered name and selected avatar, adds them to
     * the leaderboard, and opens LeaderboardActivity.
     */
    public void onclickSubmit(View view) {
        String name = etPlayerName.getText().toString().trim();
        if (name.isEmpty()) {
            Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
            return;
        }

        int checkedId = rgAvatar.getCheckedRadioButtonId();
        if (checkedId == -1) {
            Toast.makeText(this, "Please choose an avatar colour", Toast.LENGTH_SHORT).show();
            return;
        }

        Drawable avatar = ContextCompat.getDrawable(this, getAvatarResource(checkedId));

        Player player = new Player(name, avatar, finalScore);
        leaderboardInstance.updateLeaderboard(player);

        Intent intent = new Intent(this, LeaderboardActivity.class);
        startActivity(intent);
        finish();
    }

    /** Maps the selected radio button to the matching coloured-mole drawable. */
    private int getAvatarResource(int checkedId) {
        if (checkedId == R.id.rb_grey) {
            return R.drawable.img_grey_mole;
        } else if (checkedId == R.id.rb_blue) {
            return R.drawable.img_blue_mole;
        } else if (checkedId == R.id.rb_orange) {
            return R.drawable.img_orange_mole;
        } else if (checkedId == R.id.rb_green) {
            return R.drawable.img_green_mole;
        } else if (checkedId == R.id.rb_purple) {
            return R.drawable.img_purple_mole;
        } else if (checkedId == R.id.rb_pink) {
            return R.drawable.img_pink_mole;
        }
        return R.drawable.img_grey_mole;
    }
}
