
package exemplo_arvore;

public class No {          // Classe do nó
    int info;              // Informação tipo inteiro
    No left;               // Filho à esquerda
    No right;              // Filho à direita

    public No(int info) {  // Método Construtor para Inicializa os atributos da classe
        this.info = info;  // Inicializa a informação com o parâmetro recebido
        this.left = null;  // Inicializa o filho à esquerda como vazio
        this.right = null; // Inicializa o filho à direita como vazio
    }
}
