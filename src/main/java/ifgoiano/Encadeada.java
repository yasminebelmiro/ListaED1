/*  Aluno: Yasmine O belmiro
    Disciplina: Estrutura de dados 1
    Data: 26/03*/
package ifgoiano;

class Nodo {
    int Item;
    Nodo Prox;

    public Nodo(int valor) {
        this.Item = valor;
        this.Prox = null;
    }
}

class Encadeada {
    Nodo Primeiro;
    Nodo Ultimo;

    public Encadeada() {
        this.Primeiro = null;
        this.Ultimo = null;
    }

    public void inserir(int valor) {
        Nodo novo = new Nodo(valor);
        if (this.Primeiro == null) {
            this.Primeiro = novo;
            this.Ultimo = novo;
        } else {
            this.Ultimo.Prox = novo;
            this.Ultimo = novo;
        }
    }

    public static Encadeada intercalar(Encadeada l1, Encadeada l2) {
        Encadeada l3 = new Encadeada();
        Nodo p1 = l1.Primeiro;
        Nodo p2 = l2.Primeiro;

        while (p1 != null && p2 != null) {
            if (p1.Item <= p2.Item) {
                l3.inserir(p1.Item);
                p1 = p1.Prox;
            } else {
                l3.inserir(p2.Item);
                p2 = p2.Prox;
            }
        }

        while (p1 != null) {
            l3.inserir(p1.Item);
            p1 = p1.Prox;
        }

        while (p2 != null) {
            l3.inserir(p2.Item);
            p2 = p2.Prox;
        }

        return l3;
    }

    public void dividirAoMeio() {
        System.out.print("Encadeada Original: ");
        this.imprimir();

        if (this.Primeiro == null)
            return;

        Nodo devagar = Primeiro;
        Nodo rápido = Primeiro;

        while (rápido.Prox != null && rápido.Prox.Prox != null) {
            devagar = devagar.Prox;
            rápido = rápido.Prox.Prox;
        }

        Encadeada l1 = new Encadeada();
        Encadeada l2 = new Encadeada();

        Nodo atual = Primeiro;

        while (atual != devagar.Prox) {
            l1.inserir(atual.Item);
            atual = atual.Prox;
        }

        while (atual != null) {
            l2.inserir(atual.Item);
            atual = atual.Prox;
        }

        System.out.print("Nova lista 1: ");
        l1.imprimir();
        System.out.print("Nova lista 2: ");
        l2.imprimir();
    }

    public void imprimir() {
        Nodo atual = Primeiro;
        while (atual != null) {
            System.out.print(atual.Item + " ");
            atual = atual.Prox;
        }
        System.out.println();
    }

}
