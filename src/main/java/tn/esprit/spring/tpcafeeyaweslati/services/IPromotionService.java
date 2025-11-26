package tn.esprit.spring.tpcafeeyaweslati.services;

import tn.esprit.spring.tpcafeeyaweslati.Entities.Promotion;
import java.util.List;

public interface IPromotionService {
    Promotion addPromotion(Promotion promotion);
    List<Promotion> savePromotions(List<Promotion> promotions);
    Promotion selectPromotionByIdWithGet(Long id);
    Promotion selectPromotionByIdWithOrElse(Long id);
    List<Promotion> selectAllPromotions();
    void deletePromotion(Promotion promotion);
    void deleteAllPromotions();
    void deletePromotionById(Long id);
    long countingPromotions();
    boolean verifPromotionById(Long id);
}
