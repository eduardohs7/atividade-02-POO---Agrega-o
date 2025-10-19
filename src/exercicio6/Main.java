package exercicio6;

import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        Professor p1 = new Professor("Samara Souza");
        Turma t = new Turma("ADS-B");
        t.setProfessor(p1);
        t.resumo();

        Professor p2 = new Professor("Eduardo Maia");
        t.setProfessor(p2);
        t.resumo();
    }
}
