# Wack-A-Mole

An Android version of the classic Whack-a-Mole game for COMPX202 / Y05853
Assignment Two.

Moles pop up in random holes on a 3x3 grid. Tap a mole to score a point; a round
lasts 30 seconds. When time is up you enter your name and pick an avatar colour,
and the score is added to a top-five leaderboard.

Student ID: 2238916020

## What's in here

Four activities:

- `MainActivity` - start the game or open the leaderboard
- `GameActivity` - the 3x3 grid, timer and score
- `PlayerActivity` - name and avatar entry after a round
- `LeaderboardActivity` - the top five scores

Four supporting classes:

- `Mole` - one hole and whether its mole is showing
- `Player` - name, avatar and score
- `GameLogic` - the mole loop, countdown and scoring
- `Leaderboard` - a Singleton that keeps the scores between screens

The drawables under `res/drawable/` and the layouts under `res/layout/` came with
the assignment. Full-size copies of the reference screenshots and diagrams are
in `docs/screenshots/`.

## Build

Open the project folder in Android Studio and run the `app` configuration on a
device or emulator, or:

```bash
./gradlew assembleDebug
```
