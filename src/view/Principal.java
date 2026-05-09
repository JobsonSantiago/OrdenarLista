package view;

import controller.*;
import model.*;

public class Principal {

	public static void main(String[] args) {
		BubbleSortLista bs = new BubbleSortLista();
		Lista<Integer> l = new Lista<>();
		try {
			l.addFirst(10);
			l.addLast(5);
			l.addLast(8);
			l.addLast(1);
			l.addFirst(9);
			l.addLast(2);
			l.addLast(4);
			l.addLast(7);
			l.addLast(3);
			l.addLast(6);
			bs.bubbleSort(l);
			for (int i = 0; i < l.size(); i++) {
				System.out.print(l.get(i) + " ");
			}
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}

	}

}
