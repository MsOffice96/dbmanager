package org.example.dbmanager.repository.oracle;

import org.example.dbmanager.model.entity.oracle.TestTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TestTableRepository extends JpaRepository<TestTable, Long> {

}
