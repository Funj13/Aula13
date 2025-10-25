
class No {
    String valor;
    No anterior;
    No proximo;

    public No(String valor) {
        this.valor = valor;
        this.anterior = null;
        this.proximo = null;
    }
}

class ListaDuplamenteEncadeada {
    private No inicio;
    private No fim;
    private int tamanho;

    public ListaDuplamenteEncadeada() {
        inicio = null;
        fim = null;
        tamanho = 0;
    }

    public boolean estaVazia() {
        return inicio == null;
    }

    public int tamanho() {
        return tamanho;
    }

    public void inserir(String valor) {
        No novo = new No(valor);
        if (estaVazia()) {
            inicio = fim = novo;
        } else {
            fim.proximo = novo;
            novo.anterior = fim;
            fim = novo;
        }
        tamanho++;
    }

    public void inserirInicio(String valor) {
        No novo = new No(valor);
        if (estaVazia()) {
            inicio = fim = novo;
        } else {
            novo.proximo = inicio;
            inicio.anterior = novo;
            inicio = novo;
        }
        tamanho++;
    }

    public void inserirPosicao(int posicao, String valor) {
        if (posicao < 0 || posicao > tamanho) {
            System.out.println("Posição inválida: " + posicao);
            return;
        }
        if (posicao == 0) { inserirInicio(valor); return; }
        if (posicao == tamanho) { inserir(valor); return; }

        No atual = inicio;
        for (int i = 0; i < posicao - 1; i++) atual = atual.proximo;

        No novo = new No(valor);
        novo.proximo = atual.proximo;
        novo.anterior = atual;
        atual.proximo.anterior = novo;
        atual.proximo = novo;
        tamanho++;
    }

    public void removerInicio() {
        if (estaVazia()) return;
        if (inicio == fim) {
            inicio = fim = null;
        } else {
            inicio = inicio.proximo;
            inicio.anterior = null;
        }
        tamanho--;
    }

    public void removerFim() {
        if (estaVazia()) return;
        if (inicio == fim) {
            inicio = fim = null;
        } else {
            fim = fim.anterior;
            fim.proximo = null;
        }
        tamanho--;
    }

    public void removerPosicao(int posicao) {
        if (posicao < 0 || posicao >= tamanho) {
            System.out.println("Posição inválida: " + posicao);
            return;
        }
        if (posicao == 0) { removerInicio(); return; }
        if (posicao == tamanho - 1) { removerFim(); return; }

        No atual = inicio;
        for (int i = 0; i < posicao; i++) atual = atual.proximo;
        atual.anterior.proximo = atual.proximo;
        atual.proximo.anterior = atual.anterior;
        tamanho--;
    }

    public boolean contem(String valor) {
        No atual = inicio;
        while (atual != null) {
            if (atual.valor.equalsIgnoreCase(valor)) return true;
            atual = atual.proximo;
        }
        return false;
    }

    public void esvaziar() {
        inicio = fim = null;
        tamanho = 0;
    }

    public void exibir() {
        if (estaVazia()) { System.out.println("Lista vazia!"); return; }
        No atual = inicio;
        System.out.print("Lista: ");
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }
}

public class aula13 {
    public static void main(String[] args) {
        ListaDuplamenteEncadeada lista = new ListaDuplamenteEncadeada();

        System.out.println("1) Adicione Homer e Marge e imprima:");
        lista.inserir("Homer");
        lista.inserir("Marge");
        lista.exibir();

        System.out.println("\n2) Esvazie a lista e imprima:");
        lista.esvaziar();
        lista.exibir();

        System.out.println("\n3) Adicione Homer. Depois Bart na posição 0 e Moll na posição 1:");
        lista.inserir("Homer");
        lista.inserirPosicao(0, "Bart");
        lista.inserirPosicao(1, "Moll");
        lista.exibir();

        System.out.println("\n4) Esvazie a lista:");
        lista.esvaziar();
        lista.exibir();

        System.out.println("\n5) Adicione Homer e Bart, depois Lisa no início:");
        lista.inserir("Homer");
        lista.inserir("Bart");
        lista.inserirInicio("Lisa");
        lista.exibir();
        System.out.println("Tamanho: " + lista.tamanho());

        System.out.println("\n6) Esvazie a lista:");
        lista.esvaziar();
        lista.exibir();

        System.out.println("\n7) Adicione Homer e Maggie. Depois Bart na posição 0 e Marge na posição 1:");
        lista.inserir("Homer");
        lista.inserir("Maggie");
        lista.inserirPosicao(0, "Bart");
        lista.inserirPosicao(1, "Marge");
        lista.exibir();
        System.out.println("Lisa está na lista? " + lista.contem("Lisa"));

        System.out.println("\n8) Esvazie a lista:");
        lista.esvaziar();
        lista.exibir();

        System.out.println("\n9) Adicione Homer e Bart e imprima:");
        lista.inserir("Homer");
        lista.inserir("Bart");
        lista.exibir();
        System.out.println("Tamanho: " + lista.tamanho());

        System.out.println("\n10) Verifique se Marge, Homer, Bart e Maggie estão na lista:");
        System.out.println("Marge: " + lista.contem("Marge"));
        System.out.println("Homer: " + lista.contem("Homer"));
        System.out.println("Bart: " + lista.contem("Bart"));
        System.out.println("Maggie: " + lista.contem("Maggie"));
        System.out.println("Tamanho: " + lista.tamanho());

        System.out.println("\n11) Esvazie a lista:");
        lista.esvaziar();
        lista.exibir();

        System.out.println("\n12) Adicione Homer e Bart no começo, depois Marge, Maggie (pos 1), Ned Flanders (começo) e Sr. Burns (fim):");
        lista.inserirInicio("Bart");
        lista.inserirInicio("Homer");
        lista.inserir("Marge");
        lista.inserirPosicao(1, "Maggie");
        lista.inserirInicio("Ned Flanders");
        lista.inserir("Sr. Burns");
        lista.exibir();

        System.out.println("\n13) Remova do fim e imprima:");
        lista.removerFim();
        lista.exibir();

        System.out.println("\n14) Remova posição 1 e imprima:");
        lista.removerPosicao(1);
        lista.exibir();
        System.out.println("Tamanho: " + lista.tamanho());

        System.out.println("\n15) Verifique se Marge, Homer, Bart e Maggie estão na lista:");
        System.out.println("Marge: " + lista.contem("Marge"));
        System.out.println("Homer: " + lista.contem("Homer"));
        System.out.println("Bart: " + lista.contem("Bart"));
        System.out.println("Maggie: " + lista.contem("Maggie"));
        System.out.println("Tamanho: " + lista.tamanho());

        System.out.println("\n16) Remova do começo e imprima:");
        lista.removerInicio();
        lista.exibir();
        System.out.println("Tamanho: " + lista.tamanho());

        System.out.println("\n17) Verifique se Marge, Homer, Bart e Maggie estão na lista:");
        System.out.println("Marge: " + lista.contem("Marge"));
        System.out.println("Homer: " + lista.contem("Homer"));
        System.out.println("Bart: " + lista.contem("Bart"));
        System.out.println("Maggie: " + lista.contem("Maggie"));
        System.out.println("Tamanho: " + lista.tamanho());

        System.out.println("\n18) Esvazie a lista e imprima:");
        lista.esvaziar();
        lista.exibir();
    }
}
