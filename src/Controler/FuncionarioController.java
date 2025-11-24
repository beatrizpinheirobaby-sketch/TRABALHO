package Controler;

import Model.Expreso;
import Model.Latte;
import Model.Mocha;

import java.util.Scanner;

public class FuncionarioController {
    Scanner sc = new Scanner(System.in);

    public void levarCliente () {
        System.out.println("levando cliente até uma mesa\n");
    }

    public void preparo (int n) {
        if (n == 1) {
            Expreso cafe = new Expreso();
            cafe.preparar();
        }
        if (n == 2) {
            Mocha mocha = new Mocha();
            mocha.preparar();
        }
        if (n == 3) {
            Latte latte = new Latte();
            latte.preparar();
        }
    }

    public void entregar () {
        System.out.println("pedido entregue para cliente\n");
    }

    public void receberFeedback (int n) {
        if (n == 1) {
            System.out.println("refazer pedido\n");
        } else {
            System.out.println("tenha um bom cafe\n");
        }
    }
}
