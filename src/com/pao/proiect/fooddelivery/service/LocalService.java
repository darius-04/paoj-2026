package com.pao.proiect.fooddelivery.service;
import com.pao.proiect.fooddelivery.model.Local;
import com.pao.proiect.fooddelivery.repository.LocalRepository;
import java.util.Collections;
import java.util.List;

public class LocalService {
    private static LocalService instance = null;
    private final LocalRepository localRepo = new LocalRepository();
    private final AuditService audit = AuditService.getInstance();
    private LocalService() {}
    public static synchronized LocalService getInstance() {
        if (instance == null) instance = new LocalService(); return instance;
    }
    public void adaugaLocal(Local l) { audit.logActiune("adauga_local"); localRepo.save(l); }
    public void adaugaProdusInMeniu(int idLocal, String nume, double pret) { audit.logActiune("adauga_produs_meniu"); localRepo.saveProdus(idLocal, nume, pret); }
    public void stergeLocal(int id) { audit.logActiune("sterge_local"); localRepo.delete(id); }
    public List<Local> listeazaToateSortateAlfabetic() {
        audit.logActiune("listeaza_localuri_sortat");
        List<Local> lista = localRepo.findAll(); Collections.sort(lista); return lista;
    }
}