package Ex03;

public class MergeLista {

    public static Fila merge(Fila A, Fila B) {
        Fila C = new Fila();

        Integer valA = A.remove();
        Integer valB = B.remove();

        while (valA != null && valB != null) {
            if (valA <= valB) {
                C.insere(valA);
                valA = A.remove();
            } else {
                C.insere(valB);
                valB = B.remove();
            }
        }

        while (valA != null) {
            C.insere(valA);
            valA = A.remove();
        }

        
        while (valB != null) {
            C.insere(valB);
            valB = B.remove();
        }

        return C;
    }
}

