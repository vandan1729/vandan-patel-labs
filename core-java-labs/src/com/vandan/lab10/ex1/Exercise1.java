package com.vandan.lab10.ex1;

public class Exercise1 {
    public static void main(String[] args) {
        java.io.File f = new java.io.File("core-java-labs/src/com/vandan/lab10/ex1/sample.txt");
        try {
            f.getParentFile().mkdirs();
            java.nio.file.Files.write(f.toPath(), java.util.Arrays.asList("First line", "Second line", "Third line"));
            java.util.List<String> lines = java.nio.file.Files.readAllLines(f.toPath());
            for (int i = 0; i < lines.size(); i++) {
                System.out.println((i + 1) + ": " + lines.get(i));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
