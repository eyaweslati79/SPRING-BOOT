package tn.esprit.spring.tpcafeeyaweslati.services;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.tpcafeeyaweslati.Entities.CarteFidelite;
import tn.esprit.spring.tpcafeeyaweslati.repositories.CarteFideliteRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CarteFideliteService implements ICarteFideliteService {

    private final CarteFideliteRepository carteFideliteRepository;

    @Override
    public CarteFidelite addCarteFidelite(CarteFidelite carteFidelite) {
        return carteFideliteRepository.save(carteFidelite);
    }

    @Override
    public List<CarteFidelite> saveCartesFidelite(List<CarteFidelite> cartes) {
        return carteFideliteRepository.saveAll(cartes);
    }

    @Override
    public CarteFidelite selectCarteFideliteByIdWithGet(Long id) {
        return carteFideliteRepository.findById(id).get();
    }

    @Override
    public CarteFidelite selectCarteFideliteByIdWithOrElse(Long id) {
        CarteFidelite carteTest = CarteFidelite.builder()
                .idCarteFidelite(0L)
                .pointsAccumules(0)
                .dateCreation(LocalDate.now())
                .build();
        return carteFideliteRepository.findById(id).orElse(carteTest);
    }

    @Override
    public List<CarteFidelite> selectAllCartesFidelite() {
        return carteFideliteRepository.findAll();
    }

    @Override
    public void deleteCarteFidelite(CarteFidelite carteFidelite) {
        carteFideliteRepository.delete(carteFidelite);
    }

    @Override
    public void deleteAllCartesFidelite() {
        carteFideliteRepository.deleteAll();
    }

    @Override
    public void deleteCarteFideliteById(Long id) {
        carteFideliteRepository.deleteById(id);
    }

    @Override
    public long countingCartesFidelite() {
        return carteFideliteRepository.count();
    }

    @Override
    public boolean verifCarteFideliteById(Long id) {
        return carteFideliteRepository.existsById(id);
    }
}
