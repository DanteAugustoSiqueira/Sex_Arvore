
package exemplo_arvore;

import java.util.Random;                    // Usa a biblioteca de randomização

public class Exemplo_Arvore {
    public static void main(String[] args) {
        Random rand = new Random();         // Inicializa a randomização
        Arvore arvore = new Arvore();       // Cria uma árvore binária

        for (int i = 0; i < 10; i++) {      // Fazer 10 vezes
            arvore.insert(rand.nextInt(100), arvore.root); // Insere um elemento aleatório de 0 até 99
        }

        System.out.println("\nPRE-ORDER:");
        arvore.preOrder(arvore.root);       // Navega a árvore em pré ordem

        System.out.println("\nIN-ORDER:");
        arvore.inOrder(arvore.root);        // Navega a árvore em ordem

        System.out.println("\nPOST-ORDER:");
        arvore.postOrder(arvore.root);      // Navega a árvore em pós ordem
    }
}
