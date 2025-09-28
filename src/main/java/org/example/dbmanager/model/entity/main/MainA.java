package org.example.dbmanager.model.entity.main;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "MAIN_A")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class MainA {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "DATA")
    private String data;

    public MainA(String data) {
        this.data = data;
    }
}
