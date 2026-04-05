package bridge;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TriagemTest {

    @Test
    void deveRetornarValorTriagemComRiscoBaixo() {
        RiscoPaciente risco = new RiscoBaixo();
        Triagem triagem = new Triagem(1000.0f);
        triagem.setRiscoPaciente(risco);
        assertEquals(1000.0f, triagem.calcularValor(), 0.01f);
    }

    @Test
    void deveRetornarValorTriagemComRiscoMedio() {
        RiscoPaciente risco = new RiscoMedio();
        Triagem triagem = new Triagem(1000.0f);
        triagem.setRiscoPaciente(risco);
        assertEquals(1000.0f, triagem.calcularValor(), 0.01f);
    }

    @Test
    void deveRetornarValorTriagemComRiscoAlto() {
        RiscoPaciente risco = new RiscoAlto();
        Triagem triagem = new Triagem(1000.0f);
        triagem.setRiscoPaciente(risco);
        assertEquals(1000.0f, triagem.calcularValor(), 0.01f);
    }

    @Test
    void deveRetornarValorTriagemComRiscoCritico() {
        RiscoPaciente risco = new RiscoCritico();
        Triagem triagem = new Triagem(1000.0f);
        triagem.setRiscoPaciente(risco);
        assertEquals(1000.0f, triagem.calcularValor(), 0.01f);
    }

}