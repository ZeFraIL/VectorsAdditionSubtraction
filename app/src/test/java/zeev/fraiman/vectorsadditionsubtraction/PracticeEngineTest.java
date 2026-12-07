package zeev.fraiman.vectorsadditionsubtraction;

import org.junit.Test;

import java.util.Random;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class PracticeEngineTest {

    @Test
    public void generatedTasksAreWithinBoundsAndNonZero() {
        PracticeEngine engine = new PracticeEngine(new Random(42L));
        for (PracticeEngine.Difficulty diff : PracticeEngine.Difficulty.values()) {
            int max = diff.getMaxCoord();
            for (int i = 0; i < 40; i++) {
                PracticeEngine.PracticeTask task = engine.generateTask(diff);
                assertTrue(Math.abs(task.getX1()) <= max && Math.abs(task.getY1()) <= max);
                assertTrue(Math.abs(task.getX2()) <= max && Math.abs(task.getY2()) <= max);
                assertFalse(task.getX1() == 0 && task.getY1() == 0);
                assertFalse(task.getX2() == 0 && task.getY2() == 0);
                assertFalse(task.getExpectedX() == 0 && task.getExpectedY() == 0);
            }
        }
    }

    @Test
    public void expectedAnswersMatchOperations() {
        PracticeEngine.PracticeTask add = new PracticeEngine.PracticeTask(
                3, 4, -1, 2, PracticeEngine.Operation.ADDITION, PracticeEngine.Difficulty.EASY);
        assertEquals(2, add.getExpectedX());
        assertEquals(6, add.getExpectedY());

        PracticeEngine.PracticeTask sub = new PracticeEngine.PracticeTask(
                3, 4, -1, 2, PracticeEngine.Operation.SUBTRACTION, PracticeEngine.Difficulty.MEDIUM);
        assertEquals(4, sub.getExpectedX());
        assertEquals(2, sub.getExpectedY());

        PracticeEngine.PracticeTask revSub = new PracticeEngine.PracticeTask(
                3, 4, -1, 2, PracticeEngine.Operation.REVERSE_SUBTRACTION, PracticeEngine.Difficulty.HARD);
        assertEquals(-4, revSub.getExpectedX());
        assertEquals(-2, revSub.getExpectedY());
    }

    @Test
    public void answerValidationAndStreakTracking() {
        PracticeEngine engine = new PracticeEngine(new Random(7L));
        engine.setInitialBestStreak(2);

        PracticeEngine.PracticeTask task = new PracticeEngine.PracticeTask(
                2, 3, 1, -1, PracticeEngine.Operation.ADDITION, PracticeEngine.Difficulty.EASY);

        assertTrue(engine.isAnswerCorrect(task, 3f, 2f, 0.5f));
        assertTrue(engine.isAnswerCorrect(task, 3.2f, 1.8f, 0.5f));
        assertFalse(engine.isAnswerCorrect(task, 1f, 4f, 0.5f));

        engine.recordAttempt(true);
        engine.recordAttempt(true);
        engine.recordAttempt(true);
        assertEquals(3, engine.getSolvedCount());
        assertEquals(3, engine.getCurrentStreak());
        assertEquals(3, engine.getBestStreak());
        assertEquals(100, engine.getAccuracyPercent());

        engine.recordAttempt(false);
        assertEquals(3, engine.getSolvedCount());
        assertEquals(4, engine.getAttemptCount());
        assertEquals(0, engine.getCurrentStreak());
        assertEquals(3, engine.getBestStreak());
        assertEquals(75, engine.getAccuracyPercent());
    }
}
