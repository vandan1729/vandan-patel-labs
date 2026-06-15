package com.vandan.lab10.ex2;

public class Exercise2 {
    public static void main(String[] args) {
        java.io.File f = new java.io.File("core-java-labs/src/com/vandan/lab10/ex2/sample.txt");
        try {
            f.getParentFile().mkdirs();
            java.nio.file.Files.write(f.toPath(), java.util.Arrays.asList("sample"));
            System.out.println("Exists: " + f.exists());
            System.out.println("Readable: " + f.canRead());
            System.out.println("Writable: " + f.canWrite());
            System.out.println("Is file: " + f.isFile());
            System.out.println("Length bytes: " + f.length());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
