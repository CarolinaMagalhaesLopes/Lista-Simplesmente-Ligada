package main;
import lista.*;
import modelo.*;
import modelo.Funcionario;

import java.util.List;

public class Principal {
    public static void main(String[] args) {

        Lista lista=new Lista();
        lista.inserir(new Funcionario("Carol", "Analista", 14000));
        lista.inserir(new Funcionario("José", "Desenvolvedor", 20000));
        lista.inserir(new Funcionario("Gaia", "Recepcionista", 8000));
        lista.inserir(new Funcionario("Otavio", "Segurança", 7000));


        lista.exibir();

        //Pesquisa(Procurar)
        Funcionario funcionario=(Funcionario)lista.procurar(4);
        if(funcionario==null){
            System.out.println("\nId inexistente");
        }else{
            System.out.println("\nVocê está procurando por: ");
            System.out.println(funcionario);
        }
        

        //Atualizar
        boolean atualizado = lista.atualizar(3, "Linda", "Analista", 8000);
        if(atualizado){
            System.out.println("\nAtualizado com sucesso!\n");
        }else{
            System.out.println("\nFuncionário não encontrado!\n");
        }

        lista.exibir();

        //Remover
        System.out.println("\n---Remoção---\n");
        if(lista.remover(2)){
            System.out.println("\nRemovido com sucesso!\n");
        }else{
            System.out.println( "\nId não encontrado\n");
        }
        lista.exibir();

        //Contagem do No
        System.out.println("\nQuantidade de No: " + lista.contadorNo());

        //inserir um nó em 
        // qualquer posição da lista, exceto no início e no final
        Funcionario f3 = new Funcionario("Maria", "Dev", 4000);
        boolean inserir=lista.inserirPosicao(f3, 5);
        if(inserir){
            System.out.println("\nInserido com sucesso!\n");
        }else{
            System.out.println("\nNão é possível inserir nessa posição.\n");
        }
        lista.exibir();

    }
}
