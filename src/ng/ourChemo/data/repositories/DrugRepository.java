package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Drug;

public interface DrugRepository {
    void saveDrug(Drug drug);
    void deleteDrug(Drug drug);
    void deleteAll();
    long drugCount();
    void updateDrug(Drug updatedDrug);
    Drug findByName(String drugName);
}
