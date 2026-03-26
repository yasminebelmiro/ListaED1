package ifgoiano;

class Nodo2 {
    int Item;
    Nodo2 Prox;

    public Nodo2(int valor) {
        this.Item = valor;
    }
}

class EncadeadaCircular {
    Nodo2 ultimo; 

    public void inserir(int valor) {
        Nodo2 novo = new Nodo2(valor);
        if (ultimo == null) {
            ultimo = novo;
            ultimo.Prox = ultimo;
        } else {
            novo.Prox = ultimo.Prox; 
            ultimo.Prox = novo;      
            ultimo = novo;           
        }
    }

    public int josephus(int n, int m) {
        for (int i = 1; i <= n; i++) {
            this.inserir(i);
        }

        System.out.print("Lista original: ");
        imprimir();

        System.out.print("Ordem de eliminação: ");

        Nodo2 anterior = ultimo; 

        while (n > 1) {
            for (int i = 0; i < m; i++) {
                anterior = anterior.Prox;
            }

            Nodo2 eliminado = anterior.Prox;
            System.out.print(eliminado.Item + " ");

            anterior.Prox = eliminado.Prox;

            if (eliminado == ultimo) {
                ultimo = anterior;
            }

            n--;
        }

        System.out.println("\nSobrevivente: " + ultimo.Item);
        return ultimo.Item;
    }

    public void imprimir() {
        if (ultimo == null) return;
        Nodo2 atual = ultimo.Prox; 
        do {
            System.out.print(atual.Item + " ");
            atual = atual.Prox;
        } while (atual != ultimo.Prox);
        System.out.println();
    }
}