package Lista;

public class Lista {

    private Celula cabeca;
    private Celula cauda;

    private int totalElementos = 0;

    public void adicionarNoComeco(Object elemento) {

        Celula celula = new Celula(this.cabeca, elemento);

        this.cabeca = celula;
        if (this.totalElementos == 0) {
            this.cauda = celula;
        }

        this.totalElementos++;
    }

    public void adicionarNoFinal(Object elemento) {
        if (this.totalElementos == 0) {
            adicionarNoComeco(elemento);
        } else {
            Celula celula = new Celula(elemento);
            this.cauda.setProximo(celula);
            this.cauda = celula;
            this.totalElementos++;
        }
    }

    public void listarElementos() {
        Celula atual = this.cabeca;

        for (int cont = 0; cont < this.totalElementos; cont++) {
            System.out.println(atual.getElemento() + "-");
            atual = atual.getProximo();
        }
        System.out.println(atual.getElemento() + "}");

    }

}
