# Wack-A-Mole — COMPX202 / Y05853 Assignment Two

An Android application that replicates the classic **Whack-a-Mole** arcade game,
built to satisfy the COMPX202/Y05853 Assignment Two specification
(*Android, UML, and Design Patterns*).

**Student ID:** 2238916020
**Repository:** 2238916020-AssignmentTwo

---

## Overview

Players tap moles that randomly appear in a 3×3 grid. A mole stays visible for
one second, a round lasts 30 seconds, and the final score is saved together with
the player's name and an avatar colour, then shown on a top-five leaderboard.

## Objectives addressed

1. Interpret UML diagrams (state + class + XML layout diagrams) for Android.
2. Build a more advanced Android application with four coordinated Activities.
3. Experiment with a design pattern — **Singleton** (`Leaderboard`).

## Structure

### Activities (Part A)
| Activity | Role |
|---|---|
| `MainActivity` | Entry point — "Play Game" / "Leaderboard" buttons |
| `GameActivity` | Hosts the 3×3 mole grid and timer |
| `PlayerActivity` | Collects player name and avatar colour after a round |
| `LeaderboardActivity` | Displays the top five scores |

### Java model / logic classes (Part B)
| Class | Role |
|---|---|
| `Mole` | One grid hole + its visibility state |
| `Player` | Value object: name, avatar, score |
| `GameLogic` | Round rules — `Handler` mole loop, 30s `CountDownTimer`, scoring |
| `Leaderboard` | **Singleton** storing the top 5 players |

### Resources
All supplied drawables (`img_*`) are used; the XML layouts in `res/layout/`
follow the Appendix A XML layout diagrams (weights, ids, text appearances and
the `#6750A4` purple theme).

The original full-size screenshots and UML/XML diagrams are kept in
`docs/screenshots/` for reference.

## Design pattern — Singleton

`Leaderboard.getInstance()` returns one lazily-created shared instance so the
scores survive navigation between `PlayerActivity` and `LeaderboardActivity`.
Its constructor is private and access is thread-safe via `synchronized`.

## Game flow (Appendix C state diagram)

```
Application launched → MainActivity
  "Play Game" → GameActivity --(countdown finishes)--> PlayerActivity
  "Submit" → LeaderboardActivity
  "Leaderboard" → MainActivity → LeaderboardActivity
  Back button → MainActivity → (final state)
```

`GameActivity` and `PlayerActivity` use `android:noHistory="true"` so the back
button does not return to a finished round, matching the state diagram.

## Build

Open the project root in Android Studio (Giraffe+) with Android SDK 34 installed,
then Run the `app` configuration on a Pixel 6 emulator or device.

```bash
./gradlew assembleDebug
```
