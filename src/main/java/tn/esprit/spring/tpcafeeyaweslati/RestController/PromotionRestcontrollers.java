package tn.esprit.spring.tpcafeeyaweslati.RestController;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.tpcafeeyaweslati.Entities.Promotion;
import tn.esprit.spring.tpcafeeyaweslati.services.IPromotionService;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("promotions")
public class PromotionRestcontrollers {

    private IPromotionService promotionService;

    @PostMapping
    public Promotion addPromotion(@RequestBody Promotion p) {
        return promotionService.addPromotion(p);
    }

    @PostMapping("saveAll")
    public List<Promotion> addAllPromotions(@RequestBody List<Promotion> promotions) {
        return promotionService.savePromotions(promotions);
    }

    @GetMapping
    public List<Promotion> getAll() {
        return promotionService.selectAllPromotions();
    }

    @GetMapping("/{id}")
    public Promotion findByID(@PathVariable Long id) {
        return promotionService.selectPromotionByIdWithOrElse(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        promotionService.deletePromotionById(id);
    }

    @DeleteMapping("/all")
    public void deleteAll() {
        promotionService.deleteAllPromotions();
    }

    @GetMapping("/count")
    public long countPromotions() {
        return promotionService.countingPromotions();
    }

    @GetMapping("/exists/{id}")
    public boolean exists(@PathVariable Long id) {
        return promotionService.verifPromotionById(id);
    }
}

