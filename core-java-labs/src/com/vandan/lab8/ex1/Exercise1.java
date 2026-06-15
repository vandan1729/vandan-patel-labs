package com.vandan.lab8.ex1;

public class Exercise1 {
    public static void main(String[] args) {
        // Create small sample file and copy using CopyDataThread
        java.io.File src = new java.io.File("core-java-labs/src/com/vandan/lab8/ex1/source.txt");
        try {
            src.getParentFile().mkdirs();
            java.nio.file.Files.write(src.toPath(), "HelloWorldThisIsATestFileForCopying1234567890".getBytes());
        } catch (Exception e) {
            e.printStackTrace();
        }

        try (java.io.FileInputStream fis = new java.io.FileInputStream(src);
                java.io.FileOutputStream fos = new java.io.FileOutputStream("core-java-labs/out_copy.txt")) {
            Thread t = new Thread(new CopyDataThread(fis, fos));
            t.start();
            t.join();
            System.out.println("Copy completed to core-java-labs/out_copy.txt");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
