package com.pao.proiect.fooddelivery.service;
import com.pao.proiect.fooddelivery.exception.ClientNegasitException;
import com.pao.proiect.fooddelivery.model.Client;
import com.pao.proiect.fooddelivery.repository.ClientRepository;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ClientService {
    private static ClientService instance = null;
    private final ClientRepository clientRepo = new ClientRepository();
    private final AuditService audit = AuditService.getInstance();
    private ClientService() {}
    public static synchronized ClientService getInstance() {
        if (instance == null) instance = new ClientService(); return instance;
    }
    public void adaugaClient(Client c) { audit.logActiune("inregistreaza_client"); clientRepo.save(c); }
    public Client cautaClientDupaId(int id) {
        audit.logActiune("cauta_client_id");
        return clientRepo.findById(id).orElseThrow(() -> new ClientNegasitException("Clientul cu ID-ul " + id + " nu există!"));
    }
    public Map<String, Client> obtineMapClientiDupaEmail() {
        audit.logActiune("genereaza_map_clienti");
        return clientRepo.findAll().stream().collect(Collectors.toMap(Client::getEmail, c -> c));
    }
}