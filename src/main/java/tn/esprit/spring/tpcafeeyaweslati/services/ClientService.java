package tn.esprit.spring.tpcafeeyaweslati.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.tpcafeeyaweslati.Entities.*;
import tn.esprit.spring.tpcafeeyaweslati.repositories.AdresseRepository;
import tn.esprit.spring.tpcafeeyaweslati.repositories.CarteFideliteRepository;
import tn.esprit.spring.tpcafeeyaweslati.repositories.ClientRepository;
import tn.esprit.spring.tpcafeeyaweslati.repositories.CommandeRepository;
import tn.esprit.spring.tpcafeeyaweslati.repositories.PromotionRepository;
import tn.esprit.spring.tpcafeeyaweslati.repositories.ArticleRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class ClientService implements IClientService {

    private final ClientRepository clientRepository;
    private final AdresseRepository adresseRepository;
    private final CarteFideliteRepository carteFideliteRepository;
    private final CommandeRepository commandeRepository;
    private final PromotionRepository promotionRepository;
    private final ArticleRepository articleRepository;



    @Override
    public Client addClient(Client client) {
        return clientRepository.save(client);

    }

    @Override
    public List<Client> saveClients(List<Client> clients) {
        return clientRepository.saveAll(clients);
    }

    @Override
    public Client selectClientByIdWithGet(Long id) {
        return clientRepository.findById(id).get();
    }

    @Override
    public Client selectClientByIdWithOrElse(Long id) {
        Client clientTest = Client.builder()
                .idClient(0L)
                .nom("Test")
                .prenom("Client")
                .dateNaissance(LocalDate.now())
                .build();

        return clientRepository.findById(id).orElse(clientTest);
    }

    @Override
    public List<Client> selectAllClients() {
        return clientRepository.findAll();
    }

    @Override
    public void deleteClient(Client client) {
        clientRepository.delete(client);
    }

    @Override
    public void deleteAllClients() {
        clientRepository.deleteAll();
    }

    @Override
    public void deleteClientById(Long id) {
        clientRepository.deleteById(id);
    }

    @Override
    public long countingClients() {
        return clientRepository.count();
    }

    @Override
    public boolean verifClientById(Long id) {
        return clientRepository.existsById(id);}


    @Override
    public void affecterClientAAdresse(long idAdresse, long idClient){
        // 1-recuperation de objet
    Adresse adresse = adresseRepository.findById(idAdresse).get();
    Client client = clientRepository.findById(idClient).get();
    //2-adresse:child client: parenT
        //3- on applique la regle : remplir un FK
    client.setAdresse(adresse);
    //4- persiter le changement dans le BD
    clientRepository.save(client);
    }
    public void desaffecterClientAAdresseById(long idClient) {
        Client client = clientRepository.findById(idClient).get();
        client.setAdresse(null);
        clientRepository.save(client);
    }



    @Override
    public void affecterCarteAClient(long idCarteFidelite, long idClient) {
        CarteFidelite carteFidelite = carteFideliteRepository.findById(idCarteFidelite).get();
        Client client = clientRepository.findById(idClient).get();
        client.setCarteFidelite(carteFidelite);
        clientRepository.save(client);

    }

    @Override
    public void affecterCommandeAClient(long idCommande, long idClient) {
        Commande commande = commandeRepository.findById(idCommande).get();
        Client client = clientRepository.findById(idClient).get();
        commande.setClient(client);
        commandeRepository.save(commande);


    }

    @Override
    public void affecterCommandeAClient(LocalDate dateCommande, String nom, String prenom) {
        // 1- Récupération de la commande (on prend la 1ère trouvée à cette date)
        List<Commande> commandes = commandeRepository.findByDateExactNative(dateCommande);
        Commande commande = commandes.get(0); // même style que ton .get() sans vérif

        // 2- Récupération du client par nom + prénom
        Client client = clientRepository.findByNomAndPrenom(nom, prenom);

        // 3- commande : child, client : parent -> remplir la FK dans Commande
        commande.setClient(client);

        // 4- Persister le changement en BD
        commandeRepository.save(commande);
    }

    @Override
    public void desaffecterClientDeCommande(long idCommande) {
        // 1- Récupération de la commande
        Commande commande = commandeRepository.findById(idCommande).get();

        // 2- On enlève le client (FK -> null)
        commande.setClient(null);

        // 3- Sauvegarde en BD
        commandeRepository.save(commande);
    }

    @Override
    public void affecterPromotionAArticle(long idArticle, long idPromotion) {

        Article article = articleRepository.findById(idArticle).get();
        Promotion promotion = promotionRepository.findById(idPromotion).get();

        // initialiser la liste si elle est null
        if (article.getPromotions() == null) {
            article.setPromotions(new ArrayList<>());
        }

        // ajouter la promo à la liste
        article.getPromotions().add(promotion);

        articleRepository.save(article);
    }


    @Override
    public void desaffecterPromotionDUnArticle(long idArticle, long idPromotion) {

        Article article = articleRepository.findById(idArticle).get();
        Promotion promotion = promotionRepository.findById(idPromotion).get();

        if (article.getPromotions() != null) {
            article.getPromotions().remove(promotion);
        }

        articleRepository.save(article);
    }

    @Override
    public Client ajouterClientEtCarteFidelite(Client client) {
        CarteFidelite carte = CarteFidelite.builder()
                .pointsAccumules  (0)
                .dateCreation(LocalDate.now())
                .build();
        carte = carteFideliteRepository.save(carte);
        client.setCarteFidelite(carte);
        return clientRepository.save(client);
    }

}
