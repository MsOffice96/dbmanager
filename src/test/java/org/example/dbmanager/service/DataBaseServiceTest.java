package org.example.dbmanager.service;

import org.example.dbmanager.model.entity.alpha.AlphaA;
import org.example.dbmanager.model.entity.main.MainA;
import org.example.dbmanager.repository.alpha.AlphaARepository;
import org.example.dbmanager.repository.beta.BetaARepository;
import org.example.dbmanager.repository.main.MainARepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

//import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class DataBaseServiceTest {

    @Autowired
    private DataBaseService dataBaseService;
    @Autowired
    private MainARepository mainARepository;
    @Autowired
    private AlphaARepository alphaARepository;
    @Autowired
    private BetaARepository betaARepository;

    @Test
    @Rollback(value = false)
    void mainRepo() throws Exception{
        // given
        String data = "main data";
        // when
        MainA mainA = dataBaseService.saveMain(data);
        // then
        MainA found = mainARepository.findById(mainA.getId())
                .orElseThrow(IllegalArgumentException::new);

        assertThat(found.getData()).isEqualTo(data);
    }

    @Test
    void alphaRepo() throws Exception{
        // given
        String data = "alpha data";
        // when
        AlphaA alphaA = dataBaseService.saveAlphaA(data);
        // then
        AlphaA found = alphaARepository.findById(alphaA.getId())
                .orElseThrow(IllegalArgumentException::new);

        assertThat(found.getData()).isEqualTo(data);
    }

}