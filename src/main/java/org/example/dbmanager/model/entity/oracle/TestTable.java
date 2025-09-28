package org.example.dbmanager.model.entity.oracle;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TEST_TABLE", schema = "MINSOO")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@SequenceGenerator( // SequenceGenerator
        name = "test_table_seq_gen", // JPA SequenceGenerator name
        sequenceName = "TEST_TABLE_SEQ",
        allocationSize = 1
)
public class TestTable {
    @Id @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "test_table_seq_gen")
    @Column(name = "ID")
    private Long id;

    @Column(name = "NAME")
    private String name;

    public TestTable(String name) {
        this.name = name;
    }
}
