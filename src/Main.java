//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Escola escola = new Escola("Gestão Escolar");

        Aluno aluno = new Aluno("Francisco",28, "M017");
        Aluno aluno01 = new Aluno("Pedro",25, "F47");
        Aluno aluno02 = new Aluno("Marco", 34, "Ge87");

        Professor professor = new Professor("Francisco", "Fas05");
        Professor professor01 = new Professor("Paulo", "Pas05");

        escola.adcionarAluno(aluno);
        escola.adcionarAluno(aluno01);
        escola.adcionarAluno(aluno02);

        escola.adcionarProfessor(professor);
        escola.adcionarProfessor(professor01);

        escola.listaDeAlunos();
        escola.listaDeProfessores();

    }
}