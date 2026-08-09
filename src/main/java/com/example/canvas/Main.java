package com.example.canvas;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public final class Main {
    private Main() {}

    public static void main(String[] args) throws Exception {
        CommandProcessor processor = new CommandProcessor();
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        while (true) {
            System.out.print("enter command: ");
            String input = reader.readLine();
            if (input == null) {
                break;
            }

            try {
                if (!processor.execute(input)) {
                    break;
                }
                if (processor.getCanvas() != null) {
                    System.out.println(processor.getCanvas());
                }
            } catch (RuntimeException e) {
                System.out.println("error: " + e.getMessage());
            }
        }
    }
}
