package tn.esprit.spring.tpcafeeyaweslati.services;

import tn.esprit.spring.tpcafeeyaweslati.Entities.Article;
import tn.esprit.spring.tpcafeeyaweslati.Entities.Client;

import java.time.LocalDate;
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

    void affecterClientAAdresse(long idAdresse, long idClient);

    void affecterCarteAClient(long idCarte,long idClient);
    void affecterCommandeAClient(long idCommande , long idClient);
    void affecterCommandeAClient(LocalDate dateCommande , String nomClient, String prenomClient);
    void desaffecterClientDeCommande(long idCommande);
    void affecterPromotionAArticle(long idArticle, long idPromo);
    void desaffecterPromotionDUnArticle(long idArticle, long idPromo);
    // Cascade
    Client ajouterClientEtCarteFidelite(Client client);

    void desaffecterClientAAdresseById(long idClient);
}
