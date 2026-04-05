package bridge;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InternacaoTest {

    @Test
    void deveRetornarValorInternacaoComRiscoBaixo() {
        RiscoPaciente risco = new RiscoBaixo();
        Internacao internacao = new Internacao(50.0f);
        internacao.setRiscoPaciente(risco);
        internacao.setDiasInternado(2);
        assertEquals(100.0f, internacao.calcularValor(), 0.01f);
    }

    @Test
    void deveRetornarValorInternacaoComRiscoAlto() {
        RiscoPaciente risco = new RiscoAlto(); // 20% de acréscimo
        Internacao internacao = new Internacao(50.0f);
        internacao.setRiscoPaciente(risco);
        internacao.setDiasInternado(2);
        assertEquals(120.0f, internacao.calcularValor(), 0.01f);
    }

}