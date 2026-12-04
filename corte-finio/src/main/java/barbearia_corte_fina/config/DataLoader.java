package barbearia_corte_fina.config;


import barbearia_corte_fina.model.Servico;
import barbearia_corte_fina.repository.ServicoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner initDatabase(ServicoRepository servicoRepo) {
        return args -> {
            if (servicoRepo.count() == 0) {
                servicoRepo.saveAll(List.of(
                        new Servico("Corte Masculino", "Corte tradicional ou degradê na máquina e tesoura.", new BigDecimal("35.00"), 30),
                        new Servico("Barba Completa", "Modelagem com navalha e toalha quente.", new BigDecimal("30.00"), 30),
                        new Servico("Combo Corte + Barba", "Pacote completo de cabelo e barba.", new BigDecimal("60.00"), 60),
                        new Servico("Sobrancelha", "Alinhamento e limpeza na navalha ou pinça.", new BigDecimal("15.00"), 15)
                ));
            }
        };
    }
}