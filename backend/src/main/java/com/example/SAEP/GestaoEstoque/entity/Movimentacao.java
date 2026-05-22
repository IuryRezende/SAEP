package com.example.SAEP.GestaoEstoque.entity;

import com.example.SAEP.GestaoEstoque.enums.TipoMovimentacao;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.IdGeneratorType;

import java.io.Serializable;
import java.time.Instant;

@Entity
@Table(name = "tb_movimentacoes")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Movimentacao implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_produto", nullable = false)
    private Produto produto;

    private Long quantidade;

    @Column(name = "horario_movimentacao", nullable = false, updatable = false)
    private Instant horarioMovimentacao;

    @Column(name = "tipo_movimentacao", nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoMovimentacao tipoMovimentacao;

    @PrePersist
    protected void onCreate() {
        this.horarioMovimentacao = Instant.now();
    }

}
