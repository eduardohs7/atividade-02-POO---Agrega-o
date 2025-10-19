package exercicio6;

import javax.swing.JOptionPane;

public class Turma {
    private String codigo;
    private Professor professor;

    public Turma(String codigo) {
        this.codigo = codigo;
    }

    public void setProfessor(Professor p) {
        this.professor = p;
    }

    public void resumo() {
        String nomeProf = (professor != null) ? professor.getNome() : "Sem professor";
        String msg = "Código da turma: " + codigo + "\nProfessor: " + nomeProf;
        JOptionPane.showMessageDialog(null, msg);
    }
}
