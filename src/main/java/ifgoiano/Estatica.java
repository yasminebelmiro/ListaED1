package ifgoiano;

public class Estatica {
public Object[] items;
    public int primeiro;
    public int ultimo;

    public Estatica(int tamanho) {
        this.items = new Object[tamanho];
        this.primeiro = 0;
        this.ultimo = 0;

    }

    public void inserir(Object c) {
        if (ultimo < items.length) {
            items[ultimo] = c;
            ultimo++;
        }
    }

    public static Estatica strsbstr(Estatica l1, int i1, int i2) {
        if (i1 < l1.primeiro || i2 >= l1.ultimo || i1 > i2) {
            throw new IllegalArgumentException("Índices fora dos limites da Estatica.");
        }

        int tamanhoSub = i2 - i1 + 1;
        Estatica subEstatica = new Estatica(tamanhoSub);

        for (int i = i1; i <= i2; i++) {
            subEstatica.inserir(l1.items[i]);
        }

        return subEstatica;
    }
}
