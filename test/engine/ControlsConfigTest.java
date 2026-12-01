package engine;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.event.KeyEvent;
import java.util.prefs.Preferences;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ControlsConfigTest {

    private static final Preferences PREFS =
            Preferences.userNodeForPackage(ControlsConfig.class);

    private String originalLeft;
    private String originalRight;
    private String originalFire;

    @BeforeEach
    void setUp() {
        originalLeft = PREFS.get("left", null);
        originalRight = PREFS.get("right", null);
        originalFire = PREFS.get("fire", null);

        PREFS.remove("left");
        PREFS.remove("right");
        PREFS.remove("fire");
    }

    @AfterEach
    void tearDown() {
        restorePref("left", originalLeft);
        restorePref("right", originalRight);
        restorePref("fire", originalFire);
    }

    private void restorePref(String key, String value) {
        if (value == null) {
            PREFS.remove(key);
        } else {
            PREFS.put(key, value);
        }
    }

    @Test
    @DisplayName("Default key bindings are returned when no custom keys are set")
    void testDefaultKeys() {
        assertEquals(KeyEvent.VK_LEFT, ControlsConfig.getKey(ControlsConfig.LEFT));
        assertEquals(KeyEvent.VK_RIGHT, ControlsConfig.getKey(ControlsConfig.RIGHT));
        assertEquals(KeyEvent.VK_SPACE, ControlsConfig.getKey(ControlsConfig.FIRE));
    }

    @Test
    @DisplayName("Setting custom keys updates the stored bindings")
    void testSetKeyUpdatesBindings() {
        ControlsConfig.setKey(ControlsConfig.LEFT, KeyEvent.VK_A);
        ControlsConfig.setKey(ControlsConfig.RIGHT, KeyEvent.VK_D);
        ControlsConfig.setKey(ControlsConfig.FIRE, KeyEvent.VK_W);

        assertEquals(KeyEvent.VK_A, ControlsConfig.getKey(ControlsConfig.LEFT));
        assertEquals(KeyEvent.VK_D, ControlsConfig.getKey(ControlsConfig.RIGHT));
        assertEquals(KeyEvent.VK_W, ControlsConfig.getKey(ControlsConfig.FIRE));
    }

    @Test
    @DisplayName("Resetting keys back to defaults restores initial bindings")
    void testResetToDefaultKeys() {
        ControlsConfig.setKey(ControlsConfig.LEFT, KeyEvent.VK_Q);
        ControlsConfig.setKey(ControlsConfig.LEFT, KeyEvent.VK_LEFT);

        assertEquals(KeyEvent.VK_LEFT, ControlsConfig.getKey(ControlsConfig.LEFT));
    }

    @Test
    @DisplayName("Unknown or unconfigured actions return VK_UNDEFINED and ignore setKey")
    void testInvalidActions() {
        ControlsConfig.setKey(ControlsConfig.BUFF, KeyEvent.VK_B);
        ControlsConfig.setKey(-1, KeyEvent.VK_X);
        ControlsConfig.setKey(99, KeyEvent.VK_Z);

        assertEquals(KeyEvent.VK_UNDEFINED, ControlsConfig.getKey(ControlsConfig.BUFF));
        assertEquals(KeyEvent.VK_UNDEFINED, ControlsConfig.getKey(-1));
        assertEquals(KeyEvent.VK_UNDEFINED, ControlsConfig.getKey(99));
    }
}
