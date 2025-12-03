package tn.esprit.spring.tpcafeeyaweslati.RestController;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.tpcafeeyaweslati.Entities.Client;
import tn.esprit.spring.tpcafeeyaweslati.services.IClientService;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("clients")
public class ClientRestcontrollers {

    private final IClientService clientService;

    @PostMapping
    public Client addClient(@RequestBody Client c) {
        return clientService.addClient(c);
    }

    @PostMapping("saveAll")
    public List<Client> addAllClients(@RequestBody List<Client> clients) {
        return clientService.saveClients(clients);
    }

    @PostMapping("addWithCard")
    public Client addClientWithCard(@RequestBody Client c) {
        return clientService.ajouterClientEtCarteFidelite(c);
    }

    @GetMapping
    public List<Client> getAll() {
        return clientService.selectAllClients();
    }

    @GetMapping("/{id}")
    public Client findByID(@PathVariable Long id) {
        return clientService.selectClientByIdWithGet(id);
    }

    @GetMapping("/orElse/{id}")
    public Client findByIdOrElse(@PathVariable Long id) {
        return clientService.selectClientByIdWithOrElse(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        clientService.deleteClientById(id);
    }

    @DeleteMapping("/all")
    public void deleteAll() {
        clientService.deleteAllClients();
    }

    @GetMapping("/count")
    public long countClients() {
        return clientService.countingClients();
    }

    @GetMapping("/exists/{id}")
    public boolean exists(@PathVariable Long id) {
        return clientService.verifClientById(id);
    }

    @PutMapping("/affecterClientAAdresse/{idAdresse}/{idClient}")
    public void affecterClientAAdresse(@PathVariable Long idAdresse, @PathVariable Long idClient) {
        clientService.affecterClientAAdresse(idAdresse, idClient);
    }

    @PutMapping("/desaffecterClientAAdresse/{idClient}")
    public void desaffecterClientAAdresseById(@PathVariable long idClient) {
        clientService.desaffecterClientAAdresseById(idClient);
    }

    @PutMapping("/affecterCarte/{idCarte}/{idClient}")
    public void affecterCarteAClient(@PathVariable long idCarte, @PathVariable long idClient) {
        clientService.affecterCarteAClient(idCarte, idClient);
    }

    @PutMapping("/affecterCommande/{idCommande}/{idClient}")
    public void affecterCommandeAClient(@PathVariable long idCommande, @PathVariable long idClient) {
        clientService.affecterCommandeAClient(idCommande, idClient);
    }

    @PutMapping("/affecterCommandeByDate")
    public void affecterCommandeAClientByDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateCommande,
            @RequestParam String nom,
            @RequestParam String prenom) {
        clientService.affecterCommandeAClient(dateCommande, nom, prenom);
    }

    @PutMapping("/desaffecterCommande/{idCommande}")
    public void desaffecterClientDeCommande(@PathVariable long idCommande) {
        clientService.desaffecterClientDeCommande(idCommande);
    }

}
