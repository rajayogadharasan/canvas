package com.example.canvas;

public final class CanvasTest {
    public static void main(String[] args) {
        testCanvas();
        testLine();
        testRectangle();
        testBucketFill();
        testInvalidLine();
        testCommandValidation();
        System.out.println("All Canvas tests passed.");
    }

    private static void testCanvas() {
        Canvas c = new Canvas(5, 2);
        assertEquals(String.join("\n", "-------", "|     |", "|     |", "-------"), c.toString());
    }

    private static void testLine() {
        Canvas c = new Canvas(5, 3);
        c.drawLine(1, 2, 5, 2);
        c.drawLine(3, 1, 3, 3);
        assertEquals(String.join("\n", "-------", "|  x  |", "|xxxxx|", "|  x  |", "-------"), c.toString());
    }

    private static void testRectangle() {
        Canvas c = new Canvas(6, 4);
        c.drawRectangle(2, 1, 5, 3);
        assertEquals(String.join("\n", "--------", "| xxxx |", "| x  x |", "| xxxx |", "|      |", "--------"), c.toString());
    }

    private static void testBucketFill() {
        Canvas c = new Canvas(6, 4);
        c.drawRectangle(2, 1, 5, 3);
        c.bucketFill(1, 1, 'o');
        assertEquals(String.join("\n", "--------", "|oxxxxo|", "|ox  xo|", "|oxxxxo|", "|oooooo|", "--------"), c.toString());
    }

    private static void testInvalidLine() {
        Canvas c = new Canvas(5, 5);
        assertThrows(IllegalArgumentException.class, () -> c.drawLine(1, 1, 3, 3));
    }

    private static void testCommandValidation() {
        CommandProcessor p = new CommandProcessor();
        assertThrows(IllegalArgumentException.class, () -> p.execute("BAD"));
        assertThrows(IllegalStateException.class, () -> p.execute("L 1 1 2 1"));
    }

    private static void assertThrows(Class<? extends Throwable> type, Runnable action) {
        try {
            action.run();
        } catch (Throwable e) {
            if (type.isInstance(e)) return;
            throw new AssertionError("Expected " + type.getSimpleName() + " but got " + e.getClass().getSimpleName());
        }
        throw new AssertionError("Expected " + type.getSimpleName());
    }

    private static void assertEquals(String expected, String actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("Expected:\n" + expected + "\nActual:\n" + actual);
        }
    }
}
