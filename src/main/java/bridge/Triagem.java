package bridge;

public class Triagem extends Procedimento {

    public Triagem(float valorBase) {
        super(valorBase);
    }

    public float calcularValor() {
        return this.valorBase;
    }
}