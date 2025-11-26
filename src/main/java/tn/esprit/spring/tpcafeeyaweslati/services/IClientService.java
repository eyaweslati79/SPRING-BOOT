package tn.esprit.spring.tpcafeeyaweslati.services;

import tn.esprit.spring.tpcafeeyaweslati.Entities.Client;
import java.util.List;

public interface IClientService {
    Client addClient(Client client);
    List<Client> saveClients(List<Client> clients);
    Client selectClientByIdWithGet(Long id);
    Client selectClientByIdWithOrElse(Long id);
    List<Client> selectAllClients();
    void deleteClient(Client client);
    void deleteAllClients();
    void deleteClientById(Long id);
    long countingClients();
    boolean verifClientById(Long id);
}
