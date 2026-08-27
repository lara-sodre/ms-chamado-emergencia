package br.fiap.rm555496.ms_chamado_emergencia.repository;

import br.fiap.rm555496.ms_chamado_emergencia.entities.ChamadoEmergencia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChamadoEmergenciaRepository extends JpaRepository<ChamadoEmergencia, Long> {
}
