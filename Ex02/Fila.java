package Ex02;

public class Fila {
    private class No {
        int valor;
        No prox;
    }

    private No frente; 
    private No tras;   

    public Fila() {
        frente = null;
        tras = null;
    }

    
    public void insere(int elemento) {
        No novo = new No();
        novo.valor = elemento;
        novo.prox = null;

        if (frente == null) { 
            frente = novo;
            tras = novo;
        } else {
            tras.prox = novo;
            tras = novo;
        }

        System.out.println("Elemento " + elemento + " inserido na fila.");
    }

    
    public void remove() {
        if (frente == null) {
            System.out.println("Fila vazia, não é possível remover.");
        } else {
            int valor = frente.valor;
            frente = frente.prox;
            if (frente == null) { 
                tras = null;
            }
            System.out.println("Elemento removido: " + valor);
        }
    }

    
    public void imprime() {
        if (frente == null) {
            System.out.println("Fila vazia.");
            return;
        }

        No atual = frente;
        System.out.print("Fila: ");
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.prox;
        }
        System.out.println();
    }
}
