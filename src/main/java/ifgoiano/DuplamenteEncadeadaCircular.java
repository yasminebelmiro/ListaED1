package ifgoiano;

class Nodo4 {
    Nodo4 Ant;
    Nodo4 Prox;

    public Nodo4(int valor) {

        this.Ant = null;
        this.Prox = null;
    }
}

class DuplamenteEncadeadaCircular {
    Nodo4 Head;

    public int contarElementos() {
        if (this.Head == null) {
            return 0;
        }

        int contador = 0;
        Nodo4 atual = Head;

        do {
            contador++;
            atual = atual.Prox;
        } while (atual != Head);

        return contador;
    }
}
