package Lista;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        // TODO AUTO-generated method stub 

        Scanner in = new Scanner (System.in);
        int cont = 0;

        Lista l = new Lista();
        while (cont<=4) {
            l.adicionarNoComeco(in.nextInt());

            cont ++;
        }
        l.listarElementos();
    }
}
