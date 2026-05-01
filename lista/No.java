package lista;
import modelo.Funcionario;

public class No {
    private Funcionario funcionario;
    private No prox;

    public No(Funcionario funcionario, No prox){
    this.funcionario=funcionario;
    this.prox= prox;}

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public No getProx() {
        return prox;
    }

    public void setProx(No prox) {
        this.prox = prox;
    }

    


}


