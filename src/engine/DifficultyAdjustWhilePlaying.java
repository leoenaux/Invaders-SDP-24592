package engine;

/**
 * A temporary difficulty adjustment when the player has only one life left.
 *
 * Recovery conditions (either one):
 *  1) The player clears 3 levels while the difficulty is lowered
 *  2) Lives recovered to 2 or more
 */
public class DifficultyAdjustWhilePlaying {

    /** Number of lives at which the difficulty is lowered. */
    private static final int LOW_LIVES = 1;
    /** Number of lives at which the difficulty goes back to normal. */
    private static final int RECOVERY_LIVES = 2;
    /** Levels to clear while lowered before the difficulty goes back to normal. */
    private static final int LEVELS_TO_RECOVER = 3;
    /** Enemy bullet speed multiplier while the difficulty is lowered. */
    private static final double LOWERED_BULLET_SPEED_MULTIPLIER = 0.5;

    private static final DifficultyAdjustWhilePlaying INSTANCE =
            new DifficultyAdjustWhilePlaying();

    /** True once the player has dropped to {@link #LOW_LIVES} life. */
    private boolean tooLowLives;
    /** True once the player has cleared enough levels while lowered. */
    private boolean clearedEnoughLevels;
    /** Number of levels cleared while the difficulty is lowered. */
    private int clearedLevelsWhileActive;

    private DifficultyAdjustWhilePlaying() {
    }

    public static DifficultyAdjustWhilePlaying getInstance() {
        return INSTANCE;
    }

    /** Resets the difficulty adjustment state whenever a new game is started. */
    public void reset() {
        tooLowLives = false;
        clearedEnoughLevels = false;
        clearedLevelsWhileActive = 0;
    }

    /**
     * Updates the difficulty adjustment state from the current number of
     * lives remaining.
     *
     * @param livesRemaining Current number of lives of the player.
     */
    public void update(final int livesRemaining) {
        if (livesRemaining >= RECOVERY_LIVES) {
            reset();
            return;
        }
        if (isOnLastLife(livesRemaining) && !tooLowLives && !clearedEnoughLevels) {
            tooLowLives = true;
            clearedLevelsWhileActive = 0;
        }
    }

    /** Called when a level is cleared (when the player has lives remaining). */
    public void onLevelCleared() {
        if (!tooLowLives) {
            return;
        }
        clearedLevelsWhileActive++;
        if (clearedLevelsWhileActive >= LEVELS_TO_RECOVER) {
            clearedEnoughLevels = true;
            clearedLevelsWhileActive = 0;
        }
    }

    /**
     * Returns the enemy bullet speed, lowered while the adjustment is active.
     *
     * @param baseSpeed Normal enemy bullet speed.
     * @return Adjusted enemy bullet speed.
     */
    public double adjustEnemyBulletSpeed(final double baseSpeed) {
        if (isAdjustmentActive()) {
            return baseSpeed * LOWERED_BULLET_SPEED_MULTIPLIER;
        }
        return baseSpeed;
    }

    /** @return True while the difficulty is lowered. */
    private boolean isAdjustmentActive() {
        return tooLowLives && !clearedEnoughLevels;
    }

    /**
     * @param livesRemaining Current number of lives of the player.
     * @return True when the player is alive with {@link #LOW_LIVES} life or less.
     */
    private static boolean isOnLastLife(final int livesRemaining) {
        return livesRemaining > 0 && livesRemaining <= LOW_LIVES;
    }
}
