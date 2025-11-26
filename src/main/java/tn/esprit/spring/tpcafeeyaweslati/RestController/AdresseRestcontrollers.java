package tn.esprit.spring.tpcafeeyaweslati.RestController;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.tpcafeeyaweslati.dto.AdresseRequest;
import tn.esprit.spring.tpcafeeyaweslati.dto.AdresseResponse;
import tn.esprit.spring.tpcafeeyaweslati.services.IAdresseService;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping( "Adresses")
public class AdresseRestcontrollers {

    private IAdresseService adresseService;

    @PostMapping
    public AdresseResponse addAdresse(@RequestBody AdresseRequest a) {
        return adresseService.addAdresse(a);
    }

    @PostMapping("saveAll")
    public List<AdresseRequest> addAllAdresses(@RequestBody List<AdresseRequest> adresses) {
        return adresseService.saveAdresse(adresses);
    }

    @GetMapping
    public List<AdresseResponse> getAll() {
        return adresseService.selectAllAdresse();
    }

    @GetMapping("selectByID")
    public AdresseResponse findByID(@RequestParam Long id) {
        return adresseService.selectAdresseByIdWithOrElse(id);
    }

    @GetMapping("/{id}")
    public AdresseResponse findByID(@PathVariable long id) {
        return adresseService.selectAdresseByIdWithGet(id); // renvoie null si non trouvé
    }

    @DeleteMapping
    public void deleteAdresse(@RequestBody AdresseRequest a) {
        adresseService.deleteAdresse(a);
    }

    @DeleteMapping("/{id}")
    public void deleteAdresseById(@PathVariable long id) {
        adresseService.deleteAdresseById(id);
    }

    @DeleteMapping("/all")
    public void deleteAllAdresses() {
        adresseService.deleteAllAdresse();
    }

    @GetMapping("/count")
    public Long countingAdresse() {
        return adresseService.countingAdresse();
    }

    @GetMapping("/exists/{id}")
    public boolean verifAdresseById(@PathVariable long id) {
        return adresseService.verifAdresseById(id);
    }
}