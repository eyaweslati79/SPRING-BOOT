package tn.esprit.spring.tpcafeeyaweslati.RestController;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.tpcafeeyaweslati.Entities.Commande;
import tn.esprit.spring.tpcafeeyaweslati.services.ICommandeService;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("commandes")
public class CommandeRestcontrollers {

    private ICommandeService commandeService;

    @PostMapping
    public Commande addCommande(@RequestBody Commande c) {
        return commandeService.addCommande(c);
    }

    @PostMapping("saveAll")
    public List<Commande> addAllCommandes(@RequestBody List<Commande> commandes) {
        return commandeService.saveCommandes(commandes);
    }

    @GetMapping
    public List<Commande> getAll() {
        return commandeService.selectAllCommandes();
    }

    @GetMapping("/{id}")
    public Commande findByID(@PathVariable Long id) {
        return commandeService.selectCommandeByIdWithGet(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        commandeService.deleteCommandeById(id);
    }

    @DeleteMapping("/all")
    public void deleteAll() {
        commandeService.deleteAllCommandes();
    }

    @GetMapping("/count")
    public long countCommandes() {
        return commandeService.countingCommandes();
    }

    @GetMapping("/exists/{id}")
    public boolean exists(@PathVariable Long id) {
        return commandeService.verifCommandeById(id);
    }
}

