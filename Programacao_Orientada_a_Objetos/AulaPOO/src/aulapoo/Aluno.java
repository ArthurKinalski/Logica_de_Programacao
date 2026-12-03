package aulapoo;

public class Aluno {

    private String nome;
    private int idade;
    private String turma;
    private String matricula;
    private String curso;

    public Aluno(String nome, int idade, String turma,
            String matricula, String curso) {
        setNome(nome);
        setIdade(idade);
        setTurma(turma);
        setMatricula(matricula);
        setCurso(curso);
    }

    public String getNome() {
        return nome;
    }

    public final void setNome(String nome) {
        if (nome == null || !nome.matches("[\\p{L} ]+")) {
            System.out.println("Digite um nome");
            return;
        }
        this.nome = nome.trim();
    }

    public int getIdade() {
        return idade;
    }

    public final void setIdade(int idade) {
        if (idade < 14 || idade > 20) {
            System.out.println("Digite uma idade valida");
            return;
        }
        this.idade = idade;
    }

    public String getTurma() {
        return turma;
    }

    public final void setTurma(String turma) {
        if (turma == null || turma.isBlank()) {
            System.out.println("Digite uma turma valida");
            return;
        }

        String[] turmasValidas = {
            "IA24", "IA25", "IA26",
            "AA24", "AA25", "AA26",
            "AB24", "AB25", "AB26",
            "AC24", "AC25", "AC26",
            "THA24", "THA25", "THA26",
            "THB24", "THB25", "THB26",
            "CA24", "CA25", "CA26"
        };

        boolean valida = false;

        for (String t : turmasValidas) {
            if (t.equalsIgnoreCase(turma)) {
                valida = true;
                break;
            }
        }

        if (!valida) {
            System.out.println("Digite uma turma valida");
            return;
        }
        this.turma = turma.toUpperCase().trim();
    }

    public String getMatricula() {
        return matricula;
    }

    public final void setMatricula(String matricula) {
        if (matricula == null || !matricula.matches("[0-9]{10}")) {
            System.out.println("Digite uma matricula valida");
            return;
        }
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public final void setCurso(String curso) {
        if (curso == null || curso.isBlank()) {
            System.out.println("Digite um curso valido");
            return;
        }

        String[] cursos = {
            "informatica", "controle ambiental", "hospedagem", "agropecuaria"
        };

        boolean valida = false;

        for (String c : cursos) {
            if (c.equalsIgnoreCase(curso)) {
                valida = true;
                break;
            }
        }

        if (!valida) {
            System.out.println("Digite um curso valido");
            return;
        }

        this.curso = curso.toLowerCase().trim();
    }

    public boolean maiorDeIdade() {
        return idade >= 18;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Turma: " + turma);
        System.out.println("Matricula: " + matricula);
        System.out.println("Curso: " + curso);
    }
}
