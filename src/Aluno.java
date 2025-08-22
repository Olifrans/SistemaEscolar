public class Aluno {

    private String nome;
    private int idade;
    private String matricula;
    private String telefone;

    public Aluno(String nome, int idade, String matricula, String telefone) {
        this.nome = nome;
        this.idade = idade;
        this.matricula = matricula;
        this.telefone = telefone;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getTelefone() {
        return telefone;
    }


    @Override
    public String toString() {
        return "Aluno{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                ", matricula='" + matricula + '\'' +
                ", telefone='" + telefone + '\'' +
                '}';
    }
}
