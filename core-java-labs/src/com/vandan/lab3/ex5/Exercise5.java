package com.vandan.lab3.ex5;

public class Exercise5 {

    static void analyzeString(String text) {
        // Count characters (excluding newlines)
        int charCount = 0;
        for (char c : text.toCharArray()) {
            if (c != '\n') charCount++;
        }

        // Count lines
        String[] lines = text.split("\n", -1);
        int lineCount = lines.length;

        // Count words
        String[] words = text.trim().split("\\s+");
        int wordCount = (text.trim().isEmpty()) ? 0 : words.length;

        System.out.println("Text:\n\"" + text + "\"");
        System.out.println("----------------------------");
        System.out.println("Characters : " + charCount);    // 60
        System.out.println("Lines      : " + lineCount);    // 3
        System.out.println("Words      : " + wordCount);    // 11
    }

    public static void main(String[] args) {
        String text = "Hello, World!\n"
                    + "Java is a powerful language.\n"
                    + "This is line three.";

        Exercise5.analyzeString(text);
    }
}