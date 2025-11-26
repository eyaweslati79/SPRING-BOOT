package tn.esprit.spring.tpcafeeyaweslati.services;

import tn.esprit.spring.tpcafeeyaweslati.Entities.Commande;
import java.util.List;

public interface ICommandeService {
    Commande addCommande(Commande commande);
    List<Commande> saveCommandes(List<Commande> commandes);
    Commande selectCommandeByIdWithGet(Long id);
    Commande selectCommandeByIdWithOrElse(Long id);
    List<Commande> selectAllCommandes();
    void deleteCommande(Commande commande);
    void deleteAllCommandes();
    void deleteCommandeById(Long id);
    long countingCommandes();
    boolean verifCommandeById(Long id);
}
