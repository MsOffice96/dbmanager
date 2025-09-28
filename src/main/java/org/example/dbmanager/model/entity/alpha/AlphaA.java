package org.example.dbmanager.model.entity.alpha;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ALPHA_A")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class AlphaA {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "DATA")
    private String data;

    public AlphaA(String data) {
        this.data = data;
    }
}
