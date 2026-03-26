
package ifgoiano;

public class Main {

    public static void main(String[] args) {
        System.out.println("Questão 1: ");
        Estatica lista = new Estatica(10);
        lista.inserir(1);
        lista.inserir(2);
        lista.inserir(3);
        lista.inserir(4);
        lista.inserir(5);
        lista.inserir(6);
        lista.inserir(7);
        lista.inserir(8);

        Estatica sub = Estatica.strsbstr(lista, 1, 4);

        System.out.print("Substring: ");
        for (int i = sub.primeiro; i < sub.ultimo; i++) {
            System.out.print(sub.items[i]);
        }

        System.out.println("\n-----------------------------------\n");
        System.out.println("Questão 2: ");

        Encadeada listaA = new Encadeada();
        listaA.inserir(10);
        listaA.inserir(30);
        listaA.inserir(50);

        Encadeada listaB = new Encadeada();
        listaB.inserir(20);
        listaB.inserir(40);
        listaB.inserir(60);

        System.out.print("Encadeada A: ");
        listaA.imprimir();
        System.out.print("Encadeada B: ");
        listaB.imprimir();

        Encadeada listaIntercalada = Encadeada.intercalar(listaA, listaB);

        System.out.print("Resultado: ");
        listaIntercalada.imprimir();

        System.out.println("\n-----------------------------------\n");
        System.out.println("Questão 3: ");

        Encadeada listaParaDividir = new Encadeada();
        listaParaDividir.inserir(1);
        listaParaDividir.inserir(2);
        listaParaDividir.inserir(3);
        listaParaDividir.inserir(4);
        listaParaDividir.inserir(5);

        listaParaDividir.dividirAoMeio();

        System.out.println("\n-----------------------------------\n");
        System.out.println("Questão 4: ");

        EncadeadaCircular jogo = new EncadeadaCircular();
        int vencedor = jogo.josephus(5, 2);

        System.out.println("O vencedor é a posição: " + vencedor);

        System.out.println("\n-----------------------------------\n");
        System.out.println("Questão 5: ");

        DuplamenteEncadeada minhaDuplamenteEncadeada = new DuplamenteEncadeada();

        minhaDuplamenteEncadeada.inserir(10);
        minhaDuplamenteEncadeada.inserir(20);
        minhaDuplamenteEncadeada.inserir(10);
        minhaDuplamenteEncadeada.inserir(30);

        minhaDuplamenteEncadeada.removerTodos(10); 

        System.out.println("\n-----------------------------------\n");
        System.out.println("Questão 6: ");
        DuplamenteEncadeada listaChar = new DuplamenteEncadeada();
        String palavra = "ALGORITMO";
        for (char c : palavra.toCharArray())
            listaChar.inserir(c);

        DuplamenteEncadeada sub2 = DuplamenteEncadeada.strsbstr(listaChar, 2, 6);

        Nodo3 temp = sub2.Head;
        while (temp != null) {
            System.out.print((char) temp.Item);
            temp = temp.Prox;
        }
        System.out.println("\n-----------------------------------\n");
        System.out.println("Questão 7: ");

        DuplamenteEncadeadaCircular minhaLista = new DuplamenteEncadeadaCircular();

        Nodo4 n1 = new Nodo4(10);
        Nodo4 n2 = new Nodo4(20);
        Nodo4 n3 = new Nodo4(30);

      
        n1.Prox = n2;
        n1.Ant = n3; 
        n2.Prox = n3;
        n2.Ant = n1;
        n3.Prox = n1;
        n3.Ant = n2; 

        int total = minhaLista.contarElementos();

        System.out.println("A quantidade de elementos na lista é: " + total);
    }

}
