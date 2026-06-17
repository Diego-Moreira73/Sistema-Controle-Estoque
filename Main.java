package ControleEstoque;

public class Main {

    public static void main(String[] args) {

        Produto p1 = new Produto("Smartphone", 10);

        p1.vender(3);
        System.out.println(p1.getQuantidadeEstoque());

        try {
            p1.vender(12);
        } catch (EstoqueInsuficienteException e) {
            System.out.println(e.getMessage());
        }
    }
}
