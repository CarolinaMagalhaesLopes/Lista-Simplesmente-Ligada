package lista;
import modelo.Funcionario;

/**
 * Insere um nó na lista simplesmente ligada.
 * 
 * @param funcionario Funcionario
 */
public class Lista {

    private No inicio, aux, atual;

    //Inserir
    public void inserir(Funcionario funcionario){
        if(inicio == null){
            inicio = new No(funcionario, null);
            aux=inicio;
        } else{
            atual = new No(funcionario, null);
            aux.setProx(atual);
            aux = atual;
        }
    }


    //Exibir

    public void exibir(){
        No e= inicio;
        while (e!=null) {
            System.out.println(e.getFuncionario());
            e = e.getProx();
            
        }
    }


    //Pesquisar
    public Funcionario procurar(int id) {
        No e = inicio;
        Funcionario funcionario;
        while (e != null){
            funcionario =(Funcionario) e.getFuncionario();
            if (id == funcionario.getId()) {
                return funcionario; 
            }
            e = e.getProx();
        }
        return null;
    }

    //Atualizar
    public boolean atualizar(int id, String nvNome, String nvcargo, double nvSalario){
       No e=inicio;
       

       while (e != null){
        if(e.getFuncionario().getId() == id){
            e.getFuncionario().setNome(nvNome);
            e.getFuncionario().setCargo(nvcargo);
            e.getFuncionario().setSalario(nvSalario);
            return true;
        }
        e=e.getProx();
       }
       
        return false;
    }

    //Remover 
    public boolean remover(int id){
        No remov=inicio, anterior=inicio;

        while (remov!=null) {
            if(id==remov.getFuncionario().getId()){
                break;
            }
            anterior=remov;
            remov=remov.getProx();
        }
        if(remov!=null){
            if(remov==inicio){
                inicio= remov.getProx();
                atual=anterior;
                anterior.setProx(null);
            }else if(remov==atual){
                aux=anterior;
                atual=anterior;
                anterior.setProx(null);
            }else{
                anterior.setProx(remov.getProx());
                remov.setProx(null);
            }
            return true;
        }
        return false;
    }


    //contador de no
    public int contadorNo(){
        int contador=0;
        No e =inicio;
        while(e != null){
            contador ++;
            e = e.getProx();
        }
        return contador;
    }

    //inserir um nó em qualquer posição da lista, 
    // exceto no início e no final
    public boolean inserirPosicao(Funcionario pessoa, int posicao){
        if(posicao <=1 || inicio==null){
            return false;
        }
        No e = inicio;
        int cont=1;

        while (e.getProx() != null && cont < posicao -1) {
            
            e=e.getProx();
            cont++;
        }

        if(atual.getProx()==null){
            return false;
        }

        No novoNo= new No(pessoa, e.getProx());
        
        e.setProx(novoNo);
        return true;
    }



     
}