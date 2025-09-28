package org.example.dbmanager.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.dbmanager.config.annotation.AlphaTransactional;
import org.example.dbmanager.config.annotation.BetaTransactional;
import org.example.dbmanager.model.entity.alpha.AlphaA;
import org.example.dbmanager.model.entity.beta.BetaA;
import org.example.dbmanager.model.entity.main.MainA;
import org.example.dbmanager.repository.alpha.AlphaARepository;
import org.example.dbmanager.repository.beta.BetaARepository;
import org.example.dbmanager.repository.main.MainARepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class DataBaseService {
    private final MainARepository mainARepository;
    private final AlphaARepository alphaARepository;
    private final BetaARepository betaARepository;

    @Transactional
    public MainA saveMain(String data){
        MainA mainA = new MainA(data);
        // refactor (do not return entity)
        return mainARepository.save(mainA);
    }

//    @Transactional("alphaTransactionManger")
    @AlphaTransactional
    public AlphaA saveAlphaA(String data){
        AlphaA alphaA = new AlphaA(data);
        return alphaARepository.save(alphaA);
    }

//    @Transactional("betaTransactionManger")
    @BetaTransactional
    public void saveBetaA(String data){
        BetaA alphaA = new BetaA(data);
        BetaA save = betaARepository.save(alphaA);
    }

//    @Transactional("alphaTransactionManger")
    @AlphaTransactional
    public void findAlphaA(){

    }

    @BetaTransactional
    public void findBetA(){

    }

    @AlphaTransactional
    public void findMainA(){

    }

}
