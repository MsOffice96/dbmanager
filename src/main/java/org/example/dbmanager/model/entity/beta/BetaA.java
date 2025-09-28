package org.example.dbmanager.model.entity.beta;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

@Entity
@Table(name = "BETA_A")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class BetaA {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "DATA")
    private String data;

    public BetaA(String data) {
        this.data = data;
    }
}
