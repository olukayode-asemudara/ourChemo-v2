package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Drug;

public interface DrugRepository {
    void saveDrug(Drug drug);
//    void deleteDrug();
    void deleteAll();
    long drugCount();
//    void updateDrug();
//    void findByID();
}
