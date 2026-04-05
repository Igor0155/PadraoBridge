package bridge;

public abstract class Procedimento {

    protected RiscoPaciente riscoPaciente;
    protected float valorBase;

    public Procedimento(float valorBase) {
        this.valorBase = valorBase;
    }

    public void setRiscoPaciente(RiscoPaciente riscoPaciente) {
        this.riscoPaciente = riscoPaciente;
    }

    public void setValorBase(float valorBase) {
        this.valorBase = valorBase;
    }

    public abstract float calcularValor();
}
