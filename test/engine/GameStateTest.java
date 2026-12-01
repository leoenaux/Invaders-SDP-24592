package engine;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GameStateTest {

    @Test
    void constructorShouldStoreAllGameStateValues() {
        GameState state = new GameState(3, 1450, 2, 85, 19);

        assertEquals(3, state.getLevel());
        assertEquals(1450, state.getScore());
        assertEquals(2, state.getLivesRemaining());
        assertEquals(85, state.getBulletsShot());
        assertEquals(19, state.getShipsDestroyed());
    }

    @Test
    void constructorShouldHandleZeroValues() {
        GameState state = new GameState(0, 0, 0, 0, 0);

        assertEquals(0, state.getLevel());
        assertEquals(0, state.getScore());
        assertEquals(0, state.getLivesRemaining());
        assertEquals(0, state.getBulletsShot());
        assertEquals(0, state.getShipsDestroyed());
    }

    @Test
    void distinctGameStateInstancesShouldRemainIndependent() {
        GameState firstState = new GameState(1, 200, 3, 15, 4);
        GameState secondState = new GameState(2, 650, 2, 42, 11);

        assertEquals(1, firstState.getLevel());
        assertEquals(200, firstState.getScore());
        assertEquals(3, firstState.getLivesRemaining());
        assertEquals(15, firstState.getBulletsShot());
        assertEquals(4, firstState.getShipsDestroyed());

        assertEquals(2, secondState.getLevel());
        assertEquals(650, secondState.getScore());
        assertEquals(2, secondState.getLivesRemaining());
        assertEquals(42, secondState.getBulletsShot());
        assertEquals(11, secondState.getShipsDestroyed());
    }
}
