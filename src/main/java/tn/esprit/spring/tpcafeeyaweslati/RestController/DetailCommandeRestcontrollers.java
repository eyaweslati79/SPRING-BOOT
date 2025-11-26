package tn.esprit.spring.tpcafeeyaweslati.RestController;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.tpcafeeyaweslati.Entities.DetailCommande;
import tn.esprit.spring.tpcafeeyaweslati.services.IDetailCommandeService;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("detailCommandes")
public class DetailCommandeRestcontrollers {

    private IDetailCommandeService detailCommandeService;

    @PostMapping
    public DetailCommande addDetailCommande(@RequestBody DetailCommande d) {
        return detailCommandeService.addDetailCommande(d);
    }

    @PostMapping("saveAll")
    public List<DetailCommande> addAll(@RequestBody List<DetailCommande> list) {
        return detailCommandeService.saveDetailsCommandes(list);
    }

    @GetMapping
    public List<DetailCommande> getAll() {
        return detailCommandeService.selectAllDetailsCommandes();
    }

    @GetMapping("/{id}")
    public DetailCommande findByID(@PathVariable Long id) {
        return detailCommandeService.selectDetailCommandeByIdWithOrElse(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        detailCommandeService.deleteDetailCommandeById(id);
    }

    @DeleteMapping("/all")
    public void deleteAll() {
        detailCommandeService.deleteAllDetailsCommandes();
    }

    @GetMapping("/count")
    public long count() {
        return detailCommandeService.countingDetailsCommandes();
    }

    @GetMapping("/exists/{id}")
    public boolean exists(@PathVariable Long id) {
        return detailCommandeService.verifDetailCommandeById(id);
    }
}
