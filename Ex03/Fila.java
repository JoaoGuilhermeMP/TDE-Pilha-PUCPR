package Ex03;

public class Fila {
   
    private class No {
        int valor;
        No prox;
    }

    private No frente, tras;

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
    }

    public Integer remove() {
        if (frente == null) return null;
        int valor = frente.valor;
        frente = frente.prox;
        if (frente == null) tras = null;
        return valor;
    }

    public boolean vazia() {
        return frente == null;
    }

    public void imprime() {
        No atual = frente;
        System.out.print("Fila: ");
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.prox;
        }
        System.out.println();
    }
}
