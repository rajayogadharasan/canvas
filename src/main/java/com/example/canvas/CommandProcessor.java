package com.example.canvas;

public final class CommandProcessor {
    private Canvas canvas;

    public boolean execute(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("Command cannot be empty");
        }

        String[] parts = input.trim().split("\\s+");

        switch (parts[0].toUpperCase()) {
            case "C":
                require(parts, 3, "C w h");
                canvas = new Canvas(parseInt(parts[1], "width"), parseInt(parts[2], "height"));
                return true;
            case "L":
                requireCanvas();
                require(parts, 5, "L x1 y1 x2 y2");
                canvas.drawLine(parseInt(parts[1], "x1"), parseInt(parts[2], "y1"),
                        parseInt(parts[3], "x2"), parseInt(parts[4], "y2"));
                return true;
            case "R":
                requireCanvas();
                require(parts, 5, "R x1 y1 x2 y2");
                canvas.drawRectangle(parseInt(parts[1], "x1"), parseInt(parts[2], "y1"),
                        parseInt(parts[3], "x2"), parseInt(parts[4], "y2"));
                return true;
            case "B":
                requireCanvas();
                require(parts, 4, "B x y c");
                if (parts[3].length() != 1) {
                    throw new IllegalArgumentException("Colour must be exactly one character");
                }
                canvas.bucketFill(parseInt(parts[1], "x"), parseInt(parts[2], "y"), parts[3].charAt(0));
                return true;
            case "Q":
                require(parts, 1, "Q");
                return false;
            default:
                throw new IllegalArgumentException("Unknown command: " + parts[0]);
        }
    }

    public Canvas getCanvas() {
        return canvas;
    }

    private void requireCanvas() {
        if (canvas == null) {
            throw new IllegalStateException("Create a canvas first using C w h");
        }
    }

    private void require(String[] parts, int expected, String usage) {
        if (parts.length != expected) {
            throw new IllegalArgumentException("Usage: " + usage);
        }
    }

    private int parseInt(String value, String name) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(name + " must be an integer");
        }
    }
}
