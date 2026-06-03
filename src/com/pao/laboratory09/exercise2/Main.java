package com.pao.laboratory09.exercise2;

import com.pao.laboratory09.exercise1.TipTranzactie;

import java.io.*;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.*;

public class Main {
    private static final String OUTPUT_FILE = "output/lab09_ex2.bin";
    private static final int RECORD_SIZE = 32;

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;


        int n = scanner.nextInt();


        File file = new File(OUTPUT_FILE);
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs();
        }

        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(file))) {
            for (int i = 0; i < n; i++) {
                int id = scanner.nextInt();
                double suma = scanner.nextDouble();
                String data = scanner.next();
                TipTranzactie tip = TipTranzactie.valueOf(scanner.next());

                dos.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(id).array());

                dos.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(suma).array());
                byte[] dataBytes = new byte[10];
                Arrays.fill(dataBytes, (byte) ' ');
                byte[] actualData = data.getBytes();
                System.arraycopy(actualData, 0, dataBytes, 0, Math.min(actualData.length, 10));
                dos.write(dataBytes);
                dos.write(tip == TipTranzactie.CREDIT ? 0 : 1);
                dos.write(0);

                dos.write(new byte[8]);
            }
        }

        try (RandomAccessFile raf = new RandomAccessFile(file, "rw")) {
            while (scanner.hasNext()) {
                String cmd = scanner.next();

                switch (cmd) {
                    case "READ": {
                        int idx = scanner.nextInt();

                        raf.seek((long) idx * RECORD_SIZE);
                        byte[] record = new byte[RECORD_SIZE];
                        raf.readFully(record);

                        printRecord(idx, record);
                        break;
                    }
                    case "UPDATE": {
                        int idx = scanner.nextInt();
                        String statusStr = scanner.next();
                        byte statusByte = 0;
                        if (statusStr.equals("PROCESSED")) statusByte = 1;
                        else if (statusStr.equals("REJECTED")) statusByte = 2;

                        raf.seek((long) idx * RECORD_SIZE + 23);
                        raf.write(statusByte);

                        System.out.println("Updated [" + idx + "]: " + statusStr);
                        break;
                    }
                    case "PRINT_ALL": {
                        raf.seek(0);
                        int idx = 0;

                        while (raf.getFilePointer() < raf.length()) {
                            byte[] record = new byte[RECORD_SIZE];
                            raf.readFully(record);
                            printRecord(idx, record);
                            idx++;
                        }
                        break;
                    }
                }
            }
        }

        scanner.close();
    }

    private static void printRecord(int idx, byte[] record) {

        ByteBuffer buffer = ByteBuffer.wrap(record).order(ByteOrder.LITTLE_ENDIAN);

        int id = buffer.getInt();
        double suma = buffer.getDouble();

        byte[] dataBytes = new byte[10];
        buffer.get(dataBytes);
        String data = new String(dataBytes).trim();

        byte tipByte = buffer.get();
        String tip = (tipByte == 0) ? "CREDIT" : "DEBIT";

        byte statusByte = buffer.get();
        String status = "PENDING";
        if (statusByte == 1) status = "PROCESSED";
        else if (statusByte == 2) status = "REJECTED";

        System.out.printf(Locale.US, "[%d] id=%d data=%s tip=%s suma=%.2f RON status=%s\n",
                idx, id, data, tip, suma, status);
    }
}