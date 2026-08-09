package com.example.canvas;

import java.util.ArrayDeque;
import java.util.Queue;

public final class Canvas {
    private final int width;
    private final int height;
    private final char[][] pixels;

    public Canvas(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Canvas width and height must be greater than zero");
        }
        this.width = width;
        this.height = height;
        this.pixels = new char[height][width];
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                pixels[y][x] = ' ';
            }
        }
    }

    public void drawLine(int x1, int y1, int x2, int y2) {
        validatePoint(x1, y1);
        validatePoint(x2, y2);

        if (x1 != x2 && y1 != y2) {
            throw new IllegalArgumentException("Only horizontal or vertical lines are supported");
        }

        if (y1 == y2) {
            for (int x = Math.min(x1, x2); x <= Math.max(x1, x2); x++) {
                setPixel(x, y1, 'x');
            }
        } else {
            for (int y = Math.min(y1, y2); y <= Math.max(y1, y2); y++) {
                setPixel(x1, y, 'x');
            }
        }
    }

    public void drawRectangle(int x1, int y1, int x2, int y2) {
        validatePoint(x1, y1);
        validatePoint(x2, y2);

        if (x1 >= x2 || y1 >= y2) {
            throw new IllegalArgumentException("Rectangle requires x1 < x2 and y1 < y2");
        }

        drawLine(x1, y1, x2, y1);
        drawLine(x1, y2, x2, y2);
        drawLine(x1, y1, x1, y2);
        drawLine(x2, y1, x2, y2);
    }

    public void bucketFill(int x, int y, char colour) {
        validatePoint(x, y);
        if (colour == 'x') {
            return;
        }

        char original = getPixel(x, y);
        if (original == colour) {
            return;
        }

        Queue<Point> queue = new ArrayDeque<>();
        queue.add(new Point(x, y));
        setPixel(x, y, colour);

        while (!queue.isEmpty()) {
            Point p = queue.remove();
            fill(p.x + 1, p.y, original, colour, queue);
            fill(p.x - 1, p.y, original, colour, queue);
            fill(p.x, p.y + 1, original, colour, queue);
            fill(p.x, p.y - 1, original, colour, queue);
        }
    }

    private void fill(int x, int y, char original, char colour, Queue<Point> queue) {
        if (!isInside(x, y) || getPixel(x, y) != original) {
            return;
        }
        setPixel(x, y, colour);
        queue.add(new Point(x, y));
    }

    private void validatePoint(int x, int y) {
        if (!isInside(x, y)) {
            throw new IllegalArgumentException("Point (" + x + "," + y + ") is outside the canvas");
        }
    }

    private boolean isInside(int x, int y) {
        return x >= 1 && x <= width && y >= 1 && y <= height;
    }

    private char getPixel(int x, int y) {
        return pixels[y - 1][x - 1];
    }

    private void setPixel(int x, int y, char value) {
        pixels[y - 1][x - 1] = value;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append("-".repeat(width + 2)).append('\n');
        for (int y = 0; y < height; y++) {
            result.append('|').append(pixels[y]).append('|').append('\n');
        }
        result.append("-".repeat(width + 2));
        return result.toString();
    }

    private record Point(int x, int y) {}
}
