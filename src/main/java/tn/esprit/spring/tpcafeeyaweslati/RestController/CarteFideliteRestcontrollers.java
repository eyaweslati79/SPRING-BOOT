package tn.esprit.spring.tpcafeeyaweslati.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.tpcafeeyaweslati.Entities.CarteFidelite;
import tn.esprit.spring.tpcafeeyaweslati.services.ICarteFideliteService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("cartesFidelite")
public class CarteFideliteRestcontrollers {

    private final ICarteFideliteService carteFideliteService;

    @PostMapping
    public CarteFidelite addCarte(@RequestBody CarteFidelite c) {
        return carteFideliteService.addCarteFidelite(c);
    }

    @PostMapping("saveAll")
    public List<CarteFidelite> addAllCartes(@RequestBody List<CarteFidelite> cartes) {
        return carteFideliteService.saveCartesFidelite(cartes);
    }

    @GetMapping
    public List<CarteFidelite> getAll() {
        return carteFideliteService.selectAllCartesFidelite();
    }

    @GetMapping("/{id}")
    public CarteFidelite findByID(@PathVariable Long id) {
        return carteFideliteService.selectCarteFideliteByIdWithGet(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        carteFideliteService.deleteCarteFideliteById(id);
    }

    @DeleteMapping("/all")
    public void deleteAll() {
        carteFideliteService.deleteAllCartesFidelite();
    }

    @GetMapping("/count")
    public long countCartes() {
        return carteFideliteService.countingCartesFidelite();
    }

    @GetMapping("/exists/{id}")
    public boolean exists(@PathVariable Long id) {
        return carteFideliteService.verifCarteFideliteById(id);
    }
}

