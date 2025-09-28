package org.example.dbmanager.repository.alpha;

import org.example.dbmanager.model.entity.alpha.AlphaA;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlphaARepository extends JpaRepository<AlphaA, Long> {

}
