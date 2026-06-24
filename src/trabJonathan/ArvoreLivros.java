package trabJonathan;

public class ArvoreLivros {
	private No raiz;

    public void inserir(Livro livro) {
        raiz = inserir(raiz, livro);
    }

    private No inserir(No atual, Livro livro) {
        if (atual == null)
            return new No(livro);

        if (livro.compareTo(atual.livro) < 0)
            atual.esquerda = inserir(atual.esquerda, livro); //recursao(n esquecer)
        else
            atual.direita = inserir(atual.direita, livro); //recursao(n esquecer)
        return atual;
    }

    // Em ordem
    public void emOrdem() {
        emOrdem(raiz);
    }
    private void emOrdem(No atual) {
        if (atual != null) {
            emOrdem(atual.esquerda);
            System.out.println(atual.livro);
            System.out.println("----------------");
            emOrdem(atual.direita);
        }
    }

    // Pré ordem
    public void preOrdem() {
        preOrdem(raiz);
    }

    private void preOrdem(No atual) {
        if (atual != null) {
            System.out.println(atual.livro.getTitulo());
            preOrdem(atual.esquerda);
            preOrdem(atual.direita);
        }

    }

    // Pós ordem
    public void posOrdem() {
        posOrdem(raiz);
    }
    private void posOrdem(No atual) {
        if (atual != null) {
            posOrdem(atual.esquerda);
            posOrdem(atual.direita);
            System.out.println(atual.livro.getTitulo());
        }
    }

    // Buscar
    public Livro buscar(String titulo) {
        No atual = raiz;
        while (atual != null) {
            int comp = titulo.compareToIgnoreCase(atual.livro.getTitulo());
            if (comp == 0)
                return atual.livro;
            if (comp < 0)
                atual = atual.esquerda;
            else
                atual = atual.direita;
        }
        return null;

    }

    // Remover
    public void remover(String titulo) {
        raiz = remover(raiz, titulo);
    }
    
    private No remover(No atual, String titulo) {
        if (atual == null)
            return null;

        int comp = titulo.compareToIgnoreCase(atual.livro.getTitulo());

        if (comp < 0)
            atual.esquerda = remover(atual.esquerda, titulo);

        else if (comp > 0)
            atual.direita = remover(atual.direita, titulo);

        else {

            // nó folha
            if (atual.esquerda == null && atual.direita == null)
                return null;

            // nó com apenas um filho
            if (atual.esquerda == null)
                return atual.direita;

            if (atual.direita == null)
                return atual.esquerda;

            // nó com dois filhos
            No sucessor = menor(atual.direita);
            atual.livro = sucessor.livro;
            atual.direita = remover(atual.direita, sucessor.livro.getTitulo());

        }

        return atual;
    }
    private No menor(No atual) {
        while (atual.esquerda != null)
            atual = atual.esquerda;
        return atual;
    }

}
