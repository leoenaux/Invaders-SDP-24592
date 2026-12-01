package engine;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CooldownTest {

    @Test
    void shouldStartFinishedBeforeReset() {
        Cooldown cooldown = new Cooldown(500);

        assertTrue(cooldown.checkFinished());
    }

    @Test
    void shouldNotBeFinishedImmediatelyAfterReset() {
        Cooldown cooldown = new Cooldown(5000);
        cooldown.reset();

        assertFalse(cooldown.checkFinished());
    }

    @Test
    void constructorWithNegativeDurationShouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> new Cooldown(-1));
    }

    @Test
    void setDurationShouldUpdateFixedCooldownAndHandleInvalidCases() throws InterruptedException {
        Cooldown fixedCooldown = new Cooldown(1);
        fixedCooldown.reset();
        Thread.sleep(2);
        assertTrue(fixedCooldown.checkFinished());

        fixedCooldown.setDuration(60_000);
        assertFalse(fixedCooldown.checkFinished());

        assertThrows(IllegalArgumentException.class, () -> fixedCooldown.setDuration(-5));

        Cooldown variableCooldown = new Cooldown(1000, 200);
        assertThrows(IllegalStateException.class, () -> variableCooldown.setDuration(800));
    }
}
