package tn.esprit.spring.tpcafeeyaweslati.services;

import tn.esprit.spring.tpcafeeyaweslati.Entities.CarteFidelite;
import java.util.List;

public interface ICarteFideliteService {
    CarteFidelite addCarteFidelite(CarteFidelite carteFidelite);
    List<CarteFidelite> saveCartesFidelite(List<CarteFidelite> cartes);
    CarteFidelite selectCarteFideliteByIdWithGet(Long id);
    CarteFidelite selectCarteFideliteByIdWithOrElse(Long id);
    List<CarteFidelite> selectAllCartesFidelite();
    void deleteCarteFidelite(CarteFidelite carteFidelite);
    void deleteAllCartesFidelite();
    void deleteCarteFideliteById(Long id);
    long countingCartesFidelite();
    boolean verifCarteFideliteById(Long id);
}
