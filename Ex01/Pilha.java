package Ex01;

public class Pilha {
    private class No {
        int valor;
        No prox;
    }

    private No topo; 

    public Pilha() {
        topo = null; 
    }

    
    public void insere(int elemento) {
        No novo = new No();
        novo.valor = elemento;
        novo.prox = topo;
        topo = novo;
        System.out.println("Elemento " + elemento + " inserido na pilha.");
    }

    
    public void remove() {
        if (topo == null) {
            System.out.println("Pilha vazia, não é possível remover.");
        } else {
            int valor = topo.valor;
            topo = topo.prox;
            System.out.println("Elemento removido: " + valor);
        }
    }

    
    public void imprime() {
        if (topo == null) {
            System.out.println("Pilha vazia.");
            return;
        }

        No atual = topo;
        System.out.print("Pilha: ");
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.prox;
        }
        System.out.println();
    }
}
