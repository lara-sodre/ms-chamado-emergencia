package br.fiap.rm555496.ms_chamado_emergencia.entities;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Setter
@Getter
@EqualsAndHashCode(of = "id")
@Table(name = "tb_chamado_emergencia")
public class ChamadoEmergencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String descricao;

    @Column(nullable = false)
    private String localizacao;

    @Column(nullable = false)
    private Status status;

    @Column(nullable = false)
    private Long equipeId;


}
