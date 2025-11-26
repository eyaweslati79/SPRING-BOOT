package tn.esprit.spring.tpcafeeyaweslati.services;

import tn.esprit.spring.tpcafeeyaweslati.Entities.DetailCommande;
import java.util.List;

public interface IDetailCommandeService {
    DetailCommande addDetailCommande(DetailCommande detailCommande);
    List<DetailCommande> saveDetailsCommandes(List<DetailCommande> details);
    DetailCommande selectDetailCommandeByIdWithGet(Long id);
    DetailCommande selectDetailCommandeByIdWithOrElse(Long id);
    List<DetailCommande> selectAllDetailsCommandes();
    void deleteDetailCommande(DetailCommande detailCommande);
    void deleteAllDetailsCommandes();
    void deleteDetailCommandeById(Long id);
    long countingDetailsCommandes();
    boolean verifDetailCommandeById(Long id);
}
