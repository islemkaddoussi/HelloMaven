package tn.enis.calcul;

public class MainCalcul {
    public static void main(String[] args) {
        CalculMetier cm = new CalculMetier();

        System.out.println("Addition : " + cm.addition(5, 10));
        System.out.println("Multiplication : " + cm.multiplication(5, 10));
    }
}
