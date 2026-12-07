package zeev.fraiman.vectorsadditionsubtraction;

import androidx.annotation.NonNull;

import java.util.Random;

/**
 * Pure Java engine for Practice / Quiz Mode: generates well-formed integer vector
 * addition and subtraction challenges across 3 difficulty tiers, checks user answers
 * (both drawn and typed), and tracks score, accuracy, and streaks.
 */
public final class PracticeEngine {

    public enum Difficulty {
        EASY(4),
        MEDIUM(8),
        HARD(12);

        private final int maxCoord;

        Difficulty(int maxCoord) {
            this.maxCoord = maxCoord;
        }

        public int getMaxCoord() {
            return maxCoord;
        }
    }

    public enum Operation {
        ADDITION,
        SUBTRACTION,
        REVERSE_SUBTRACTION
    }

    public static final class PracticeTask {
        private final int x1;
        private final int y1;
        private final int x2;
        private final int y2;
        @NonNull
        private final Operation operation;
        @NonNull
        private final Difficulty difficulty;

        public PracticeTask(
                int x1, int y1,
                int x2, int y2,
                @NonNull Operation operation,
                @NonNull Difficulty difficulty
        ) {
            this.x1 = x1;
            this.y1 = y1;
            this.x2 = x2;
            this.y2 = y2;
            this.operation = operation;
            this.difficulty = difficulty;
        }

        public int getX1() { return x1; }
        public int getY1() { return y1; }
        public int getX2() { return x2; }
        public int getY2() { return y2; }

        @NonNull
        public Operation getOperation() { return operation; }

        @NonNull
        public Difficulty getDifficulty() { return difficulty; }

        public int getExpectedX() {
            switch (operation) {
                case SUBTRACTION:
                    return x1 - x2;
                case REVERSE_SUBTRACTION:
                    return x2 - x1;
                case ADDITION:
                default:
                    return x1 + x2;
            }
        }

        public int getExpectedY() {
            switch (operation) {
                case SUBTRACTION:
                    return y1 - y2;
                case REVERSE_SUBTRACTION:
                    return y2 - y1;
                case ADDITION:
                default:
                    return y1 + y2;
            }
        }

        @NonNull
        public String getOperationExpression() {
            switch (operation) {
                case SUBTRACTION:
                    return "v₁ − v₂";
                case REVERSE_SUBTRACTION:
                    return "v₂ − v₁";
                case ADDITION:
                default:
                    return "v₁ + v₂";
            }
        }
    }

    private final Random random;
    private int solvedCount = 0;
    private int attemptCount = 0;
    private int currentStreak = 0;
    private int bestStreak = 0;

    public PracticeEngine() {
        this(new Random());
    }

    public PracticeEngine(@NonNull Random random) {
        this.random = random;
    }

    public void setInitialBestStreak(int bestStreak) {
        this.bestStreak = Math.max(0, bestStreak);
    }

    @NonNull
    public PracticeTask generateTask(@NonNull Difficulty difficulty) {
        int max = difficulty.getMaxCoord();
        Operation op = pickOperation(difficulty);

        for (int attempt = 0; attempt < 200; attempt++) {
            int x1 = randomIntInRange(-max, max);
            int y1 = randomIntInRange(-max, max);
            int x2 = randomIntInRange(-max, max);
            int y2 = randomIntInRange(-max, max);

            if ((x1 == 0 && y1 == 0) || (x2 == 0 && y2 == 0)) continue;
            if (x1 == x2 && y1 == y2) continue;
            if (x1 == -x2 && y1 == -y2) continue;

            PracticeTask candidate = new PracticeTask(x1, y1, x2, y2, op, difficulty);
            if (candidate.getExpectedX() == 0 && candidate.getExpectedY() == 0) continue;
            return candidate;
        }
        // Guaranteed fallback
        return new PracticeTask(3, 1, -1, 2, op, difficulty);
    }

    public boolean isAnswerCorrect(
            @NonNull PracticeTask task,
            float userX,
            float userY,
            float tolerance
    ) {
        double dist = Math.hypot(userX - task.getExpectedX(), userY - task.getExpectedY());
        return dist <= tolerance;
    }

    public void recordAttempt(boolean correct) {
        attemptCount++;
        if (correct) {
            solvedCount++;
            currentStreak++;
            if (currentStreak > bestStreak) {
                bestStreak = currentStreak;
            }
        } else {
            currentStreak = 0;
        }
    }

    public int getSolvedCount() { return solvedCount; }
    public int getAttemptCount() { return attemptCount; }
    public int getCurrentStreak() { return currentStreak; }
    public int getBestStreak() { return bestStreak; }

    public int getAccuracyPercent() {
        if (attemptCount == 0) return 0;
        return (int) Math.round((solvedCount * 100.0) / attemptCount);
    }

    private Operation pickOperation(@NonNull Difficulty difficulty) {
        if (difficulty == Difficulty.HARD) {
            int pick = random.nextInt(3);
            if (pick == 0) return Operation.ADDITION;
            if (pick == 1) return Operation.SUBTRACTION;
            return Operation.REVERSE_SUBTRACTION;
        }
        return random.nextBoolean() ? Operation.ADDITION : Operation.SUBTRACTION;
    }

    private int randomIntInRange(int min, int max) {
        return min + random.nextInt(max - min + 1);
    }
}
