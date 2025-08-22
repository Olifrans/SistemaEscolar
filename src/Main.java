//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Escola escola = new Escola("Gestão Escolar");

        Aluno aluno = new Aluno("Francisco",28, "M017", "5454545");
        Aluno aluno01 = new Aluno("Francisco",28, "M017", "5454545");



        Professor professor = new Professor("Francisco", "Fas05");
        Professor professor01 = new Professor("Paulo", "Pas05");

        escola.adcionarAluno(aluno);
        escola.adcionarAluno(aluno01);


        escola.adcionarProfessor(professor);
        escola.adcionarProfessor(professor01);

        escola.listaDeAlunos();
        escola.listaDeProfessores();

    }
}