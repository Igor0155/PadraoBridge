package bridge;

public class Internacao extends Procedimento {

    private int diasInternado;

    public Internacao(float valorBase) {
        super(valorBase);
    }

    public void setDiasInternado(int diasInternado) {
        this.diasInternado = diasInternado;
    }

    public float calcularValor() {
        return this.valorBase * this.diasInternado * (1 + this.riscoPaciente.percentualAcrescimo());
    }
}