package tn.esprit.spring.tpcafeeyaweslati.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.tpcafeeyaweslati.Entities.Promotion;
import tn.esprit.spring.tpcafeeyaweslati.repositories.PromotionRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class PromotionService implements IPromotionService {

    private final PromotionRepository promotionRepository;

    @Override
    public Promotion addPromotion(Promotion promotion) {
        return promotionRepository.save(promotion);
    }

    @Override
    public List<Promotion> savePromotions(List<Promotion> promotions) {
        return promotionRepository.saveAll(promotions);
    }

    @Override
    public Promotion selectPromotionByIdWithGet(Long id) {
        return promotionRepository.findById(id).get();
    }

    @Override
    public Promotion selectPromotionByIdWithOrElse(Long id) {
        Promotion promoTest = Promotion.builder()
                .idPromotion(0L)
                .pourcentagePromo("0%")
                .dateDebutPromo(LocalDate.now())
                .dateFinPromo(LocalDate.now().plusDays(7))
                .build();

        return promotionRepository.findById(id).orElse(promoTest);
    }

    @Override
    public List<Promotion> selectAllPromotions() {
        return promotionRepository.findAll();
    }

    @Override
    public void deletePromotion(Promotion promotion) {
        promotionRepository.delete(promotion);
    }

    @Override
    public void deleteAllPromotions() {
        promotionRepository.deleteAll();
    }

    @Override
    public void deletePromotionById(Long id) {
        promotionRepository.deleteById(id);
    }

    @Override
    public long countingPromotions() {
        return promotionRepository.count();
    }

    @Override
    public boolean verifPromotionById(Long id) {
        return promotionRepository.existsById(id);
    }
}
