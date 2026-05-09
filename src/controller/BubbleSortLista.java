package controller;
import model.*;

public class BubbleSortLista {

    public BubbleSortLista() {
        super();
    }

    public void bubbleSort(Lista<Integer> lista) throws Exception {

        int tamanho = lista.size();

        for(int i = 0; i < tamanho - 1; i++) {

            for(int j = (i + 1); j < tamanho; j++) {

                if(lista.get(i) > lista.get(j)) {
                    lista.swap(i, j);
                }
            }
        }
    }
}
