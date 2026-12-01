package engine;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Canvas;
import java.awt.Component;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputManagerTest {

    private InputManager inputManager;
    private Component dummyComponent;

    @BeforeEach
    void setUp() {
        inputManager = InputManager.getInstance();
        dummyComponent = new Canvas();

        inputManager.clearLastPressedKey();
        inputManager.keyReleased(createKeyEvent(KeyEvent.KEY_RELEASED, KeyEvent.VK_LEFT));
        inputManager.keyReleased(createKeyEvent(KeyEvent.KEY_RELEASED, KeyEvent.VK_SPACE));
        inputManager.mouseReleased(createMouseEvent(MouseEvent.MOUSE_RELEASED, 0, 0, MouseEvent.BUTTON1));
        inputManager.mouseExited(createMouseEvent(MouseEvent.MOUSE_EXITED, 0, 0, MouseEvent.NOBUTTON));
    }

    private KeyEvent createKeyEvent(int id, int keyCode) {
        return new KeyEvent(dummyComponent, id, System.currentTimeMillis(), 0, keyCode, KeyEvent.CHAR_UNDEFINED);
    }

    private MouseEvent createMouseEvent(int id, int x, int y, int button) {
        return new MouseEvent(dummyComponent, id, System.currentTimeMillis(), 0, x, y, 1, false, button);
    }

    @Test
    @DisplayName("getInstance always returns the same singleton instance")
    void testSingletonInstance() {
        assertSame(inputManager, InputManager.getInstance());
    }

    @Test
    @DisplayName("keyPressed and keyReleased update key state correctly")
    void testKeyPressedAndReleased() {
        assertFalse(inputManager.isKeyDown(KeyEvent.VK_LEFT));

        inputManager.keyPressed(createKeyEvent(KeyEvent.KEY_PRESSED, KeyEvent.VK_LEFT));
        assertTrue(inputManager.isKeyDown(KeyEvent.VK_LEFT));

        inputManager.keyReleased(createKeyEvent(KeyEvent.KEY_RELEASED, KeyEvent.VK_LEFT));
        assertFalse(inputManager.isKeyDown(KeyEvent.VK_LEFT));
    }

    @Test
    @DisplayName("consumeLastPressedKey returns the pressed key once then resets to VK_UNDEFINED")
    void testConsumeLastPressedKey() {
        inputManager.keyPressed(createKeyEvent(KeyEvent.KEY_PRESSED, KeyEvent.VK_SPACE));

        assertEquals(KeyEvent.VK_SPACE, inputManager.consumeLastPressedKey());
        assertEquals(KeyEvent.VK_UNDEFINED, inputManager.consumeLastPressedKey());
    }

    @Test
    @DisplayName("clearLastPressedKey resets lastPressedKey to VK_UNDEFINED")
    void testClearLastPressedKey() {
        inputManager.keyPressed(createKeyEvent(KeyEvent.KEY_PRESSED, KeyEvent.VK_LEFT));
        inputManager.clearLastPressedKey();

        assertEquals(KeyEvent.VK_UNDEFINED, inputManager.consumeLastPressedKey());
    }

    @Test
    @DisplayName("Out-of-bounds key codes are safely ignored")
    void testOutOfBoundsKeyCodeIgnored() {
        assertDoesNotThrow(() -> {
            inputManager.keyPressed(createKeyEvent(KeyEvent.KEY_PRESSED, -1));
            inputManager.keyPressed(createKeyEvent(KeyEvent.KEY_PRESSED, 300));
            inputManager.keyReleased(createKeyEvent(KeyEvent.KEY_RELEASED, -1));
            inputManager.keyReleased(createKeyEvent(KeyEvent.KEY_RELEASED, 300));
        });
        assertEquals(KeyEvent.VK_UNDEFINED, inputManager.consumeLastPressedKey());
    }

    @Test
    @DisplayName("Mouse movement, enter, drag, and exit update coordinates properly")
    void testMouseCoordinates() {
        inputManager.mouseMoved(createMouseEvent(MouseEvent.MOUSE_MOVED, 120, 240, MouseEvent.NOBUTTON));
        assertEquals(120, inputManager.getMouseX());
        assertEquals(240, inputManager.getMouseY());

        inputManager.mouseDragged(createMouseEvent(MouseEvent.MOUSE_DRAGGED, 50, 75, MouseEvent.BUTTON1));
        assertEquals(50, inputManager.getMouseX());
        assertEquals(75, inputManager.getMouseY());

        inputManager.mouseExited(createMouseEvent(MouseEvent.MOUSE_EXITED, 50, 75, MouseEvent.NOBUTTON));
        assertEquals(-1, inputManager.getMouseX());
        assertEquals(-1, inputManager.getMouseY());

        inputManager.mouseEntered(createMouseEvent(MouseEvent.MOUSE_ENTERED, 10, 20, MouseEvent.NOBUTTON));
        assertEquals(10, inputManager.getMouseX());
        assertEquals(20, inputManager.getMouseY());
    }

    @Test
    @DisplayName("Only left mouse button (BUTTON1) toggles mousePressed state")
    void testMousePressedAndReleased() {
        assertFalse(inputManager.isMousePressed());

        inputManager.mousePressed(createMouseEvent(MouseEvent.MOUSE_PRESSED, 10, 10, MouseEvent.BUTTON3));
        assertFalse(inputManager.isMousePressed());

        inputManager.mousePressed(createMouseEvent(MouseEvent.MOUSE_PRESSED, 10, 10, MouseEvent.BUTTON1));
        assertTrue(inputManager.isMousePressed());

        inputManager.mouseReleased(createMouseEvent(MouseEvent.MOUSE_RELEASED, 10, 10, MouseEvent.BUTTON1));
        assertFalse(inputManager.isMousePressed());
    }
}
