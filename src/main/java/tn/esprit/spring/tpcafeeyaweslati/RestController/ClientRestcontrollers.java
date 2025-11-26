package tn.esprit.spring.tpcafeeyaweslati.RestController;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.tpcafeeyaweslati.Entities.Client;
import tn.esprit.spring.tpcafeeyaweslati.services.IClientService;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("clients")
public class ClientRestcontrollers {

    private IClientService clientService;

    @PostMapping
    public Client addClient(@RequestBody Client c) {
        return clientService.addClient(c);
    }

    @PostMapping("saveAll")
    public List<Client> addAllClients(@RequestBody List<Client> clients) {
        return clientService.saveClients(clients);
    }

    @GetMapping
    public List<Client> getAll() {
        return clientService.selectAllClients();
    }

    @GetMapping("/{id}")
    public Client findByID(@PathVariable Long id) {
        return clientService.selectClientByIdWithGet(id);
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
}
