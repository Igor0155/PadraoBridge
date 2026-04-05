package bridge;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ConsultaEspecialistaTest {

    @Test
    void deveRetornarValorConsultaComRiscoBaixo() {
        RiscoPaciente risco = new RiscoBaixo();
        ConsultaEspecialista consulta = new ConsultaEspecialista(2000.0f);
        consulta.setRiscoPaciente(risco);
        assertEquals(2000.0f, consulta.calcularValor(), 0.01f);
    }

    @Test
    void deveRetornarValorConsultaComRiscoCritico() {
        RiscoPaciente risco = new RiscoCritico(); // 30% de acréscimo
        ConsultaEspecialista consulta = new ConsultaEspecialista(2000.0f);
        consulta.setRiscoPaciente(risco);
        assertEquals(2600.0f, consulta.calcularValor(), 0.01f);
    }

}