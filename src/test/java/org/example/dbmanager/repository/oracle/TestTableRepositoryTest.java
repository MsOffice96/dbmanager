package org.example.dbmanager.repository.oracle;

import org.example.dbmanager.config.annotation.OracleTransactional;
import org.example.dbmanager.model.entity.oracle.TestTable;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TestTableRepositoryTest {
    @Autowired
    TestTableRepository testTableRepository;

    @Test
    @OracleTransactional
    @Rollback(value = false)
    void oracle() throws Exception{
        // given
        TestTable fName = new TestTable("fName");
        TestTable save = testTableRepository.save(fName);

        // when

        // then
    }
}