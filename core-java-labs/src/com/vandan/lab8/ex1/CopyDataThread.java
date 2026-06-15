package com.vandan.lab8.ex1;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class CopyDataThread implements Runnable {
    private final FileInputStream in;
    private final FileOutputStream out;

    public CopyDataThread(FileInputStream in, FileOutputStream out) {
        this.in = in;
        this.out = out;
    }

    @Override
    public void run() {
        try {
            byte[] buffer = new byte[10];
            int read;
            while ((read = in.read(buffer)) != -1) {
                out.write(buffer, 0, read);
                System.out.println(read + " characters are copied");
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException ignored) {
                }
            }
            out.flush();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                in.close();
            } catch (Exception ignored) {
            }
            try {
                out.close();
            } catch (Exception ignored) {
            }
        }
    }
}
