package barbearia_corte_fina.repository;


import barbearia_corte_fina.model.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    List<Agendamento> findByUsuarioIdUsuarioOrderByIdAgendamentoDesc(Long idUsuario);
}
