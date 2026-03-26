package ifgoiano;

class Nodo3 {
    int Item;
    Nodo3 Ant;
    Nodo3 Prox;

    public Nodo3(int valor) {
        this.Item = valor;
        this.Ant = null;
        this.Prox = null;
    }
}

class DuplamenteEncadeada {
    Nodo3 Head;

    public DuplamenteEncadeada() {
        this.Head = null;
    }

    public void inserir(int valor) {
        Nodo3 novo = new Nodo3(valor);
        if (Head == null) {
            Head = novo;
        } else {
            Nodo3 atual = Head;
            while (atual.Prox != null)
                atual = atual.Prox;
            atual.Prox = novo;
            novo.Ant = atual;
        }
    }

    public void removerTodos(int valor) {
        Nodo3 atual = Head;

        while (atual != null) {
            if (atual.Item == valor) {
                // Caso 1: O elemento está na cabeça (Head)
                if (atual == Head) {
                    Head = atual.Prox;
                    if (Head != null) {
                        Head.Ant = null;
                    }
                }
                // Caso 2: O elemento está no meio ou no fim
                else {
                    atual.Ant.Prox = atual.Prox;
                    if (atual.Prox != null) {
                        atual.Prox.Ant = atual.Ant;
                    }
                }
            }
            atual = atual.Prox; // Move para o próximo para continuar a busca
        }
    }

    public static DuplamenteEncadeada strsbstr(DuplamenteEncadeada l1, int i1, int i2) {
        DuplamenteEncadeada novaDuplamenteEncadeada = new DuplamenteEncadeada();
        Nodo3 atual = l1.Head;
        int indiceAtual = 0;

        // 1. Navegar até o índice inicial (i1)
        while (atual != null && indiceAtual < i1) {
            atual = atual.Prox;
            indiceAtual++;
        }

        // 2. Copiar os elementos até o índice final (i2)
        // Garantimos que a lista original l1 não seja alterada
        while (atual != null && indiceAtual <= i2) {
            novaDuplamenteEncadeada.inserir(atual.Item);
            atual = atual.Prox;
            indiceAtual++;
        }

        return novaDuplamenteEncadeada;
    }
}
