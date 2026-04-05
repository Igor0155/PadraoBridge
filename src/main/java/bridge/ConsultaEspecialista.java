package bridge;

public class ConsultaEspecialista extends Procedimento {

    public ConsultaEspecialista(float valorBase) {
        super(valorBase);
    }

    public float calcularValor() {
        return this.valorBase * (1 + this.riscoPaciente.percentualAcrescimo());
    }
}