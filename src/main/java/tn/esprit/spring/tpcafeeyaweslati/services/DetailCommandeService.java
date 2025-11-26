package tn.esprit.spring.tpcafeeyaweslati.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.tpcafeeyaweslati.Entities.DetailCommande;
import tn.esprit.spring.tpcafeeyaweslati.repositories.DetailCommandeRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class DetailCommandeService implements IDetailCommandeService {

    private final DetailCommandeRepository detailCommandeRepository;

    @Override
    public DetailCommande addDetailCommande(DetailCommande detailCommande) {
        return detailCommandeRepository.save(detailCommande);
    }

    @Override
    public List<DetailCommande> saveDetailsCommandes(List<DetailCommande> details) {
        return detailCommandeRepository.saveAll(details);
    }

    @Override
    public DetailCommande selectDetailCommandeByIdWithGet(Long id) {
        return detailCommandeRepository.findById(id).get();
    }

    @Override
    public DetailCommande selectDetailCommandeByIdWithOrElse(Long id) {
        DetailCommande detailTest = DetailCommande.builder()
                .idDetailCommande(0L)
                .quantiteArticle(0)
                .sousTotalDetailArticle(0)
                .sousTotalDetailArticleApresPromo(0)
                .build();

        return detailCommandeRepository.findById(id).orElse(detailTest);
    }

    @Override
    public List<DetailCommande> selectAllDetailsCommandes() {
        return detailCommandeRepository.findAll();
    }

    @Override
    public void deleteDetailCommande(DetailCommande detailCommande) {
        detailCommandeRepository.delete(detailCommande);
    }

    @Override
    public void deleteAllDetailsCommandes() {
        detailCommandeRepository.deleteAll();
    }

    @Override
    public void deleteDetailCommandeById(Long id) {
        detailCommandeRepository.deleteById(id);
    }

    @Override
    public long countingDetailsCommandes() {
        return detailCommandeRepository.count();
    }

    @Override
    public boolean verifDetailCommandeById(Long id) {
        return detailCommandeRepository.existsById(id);
    }
}
