package engine;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameSettingsTest {

    @Test
    void constructorStoresAllValues() {
        GameSettings settings = new GameSettings(5, 4, 60, 2000);
        assertEquals(5, settings.getFormationWidth());
        assertEquals(4, settings.getFormationHeight());
        assertEquals(60, settings.getBaseSpeed());
        assertEquals(2000, settings.getShootingFrecuency());
    }

    @Test
    void shortConstructorUsesDefaultInitialPosition() {
        GameSettings settings = new GameSettings(5, 4, 60, 2000);
        assertEquals(20, settings.getInitialX());
        assertEquals(100, settings.getInitialY());
    }

    @Test
    void longConstructorStoresInitialPosition() {
        GameSettings settings = new GameSettings(5, 4, 60, 2000, 50, 150);
        assertEquals(5, settings.getFormationWidth());
        assertEquals(4, settings.getFormationHeight());
        assertEquals(60, settings.getBaseSpeed());
        assertEquals(2000, settings.getShootingFrecuency());
        assertEquals(50, settings.getInitialX());
        assertEquals(150, settings.getInitialY());
    }

    @Test
    void zeroValuesAreKept() {
        GameSettings settings = new GameSettings(0, 0, 0, 0, 0, 0);
        assertEquals(0, settings.getFormationWidth());
        assertEquals(0, settings.getFormationHeight());
        assertEquals(0, settings.getBaseSpeed());
        assertEquals(0, settings.getShootingFrecuency());
        assertEquals(0, settings.getInitialX());
        assertEquals(0, settings.getInitialY());
    }

    @Test
    void negativeInitialPositionIsKept() {
        GameSettings settings = new GameSettings(1, 1, 1, 1, -10, -20);
        assertEquals(-10, settings.getInitialX());
        assertEquals(-20, settings.getInitialY());
    }

    @Test
    void settingsAreIndependent() {
        GameSettings first = new GameSettings(1, 2, 3, 4);
        GameSettings second = new GameSettings(5, 6, 7, 8, 9, 10);
        assertEquals(1, first.getFormationWidth());
        assertEquals(20, first.getInitialX());
        assertEquals(8, second.getShootingFrecuency());
        assertEquals(10, second.getInitialY());
    }
}
