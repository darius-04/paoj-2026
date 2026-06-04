package com.pao.proiect.fooddelivery.service;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;

public class AuditService {
    private static AuditService instance = null;
    private static final String CSV_PATH = "audit.csv";
    private AuditService() {}
    public static synchronized AuditService getInstance() {
        if (instance == null) instance = new AuditService(); return instance;
    }
    public synchronized void logActiune(String numeActiune) {
        try (FileWriter fw = new FileWriter(CSV_PATH, true); PrintWriter pw = new PrintWriter(fw)) {
            pw.println(numeActiune + "," + LocalDateTime.now());
        } catch (IOException e) { System.err.println("Eroare audit"); }
    }
}