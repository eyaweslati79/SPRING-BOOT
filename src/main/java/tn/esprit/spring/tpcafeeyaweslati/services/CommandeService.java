package tn.esprit.spring.tpcafeeyaweslati.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.tpcafeeyaweslati.Entities.Commande;
import tn.esprit.spring.tpcafeeyaweslati.Entities.StatusCommande;
import tn.esprit.spring.tpcafeeyaweslati.repositories.CommandeRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class CommandeService implements ICommandeService {

    private final CommandeRepository commandeRepository;

    @Override
    public Commande addCommande(Commande commande) {
        return commandeRepository.save(commande);
    }

    @Override
    public List<Commande> saveCommandes(List<Commande> commandes) {
        return commandeRepository.saveAll(commandes);
    }

    @Override
    public Commande selectCommandeByIdWithGet(Long id) {
        return commandeRepository.findById(id).get();
    }

    @Override
    public Commande selectCommandeByIdWithOrElse(Long id) {
        Commande commandeTest = Commande.builder()
                .idCommande(0L)
                .dateCommande(LocalDate.now())
                .totalCommande(0)
                .statusCommande(StatusCommande.EN_COURS) // valeur par défaut
                .build();

        return commandeRepository.findById(id).orElse(commandeTest);
    }

    @Override
    public List<Commande> selectAllCommandes() {
        return commandeRepository.findAll();
    }

    @Override
    public void deleteCommande(Commande commande) {
        commandeRepository.delete(commande);
    }

    @Override
    public void deleteAllCommandes() {
        commandeRepository.deleteAll();
    }

    @Override
    public void deleteCommandeById(Long id) {
        commandeRepository.deleteById(id);
    }

    @Override
    public long countingCommandes() {
        return commandeRepository.count();
    }

    @Override
    public boolean verifCommandeById(Long id) {
        return commandeRepository.existsById(id);
    }
}
