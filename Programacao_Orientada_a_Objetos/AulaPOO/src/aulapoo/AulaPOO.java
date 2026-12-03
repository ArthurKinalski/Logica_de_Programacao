package aulapoo;

public class AulaPOO {

    public static void main(String[] args) {

        Carro carro1 = new Carro(
                "KIA",
                "Cerato",
                "Prateado",
                2011
        );
        Carro carro2 = new Carro(
                "Vapid",
                "Stanier",
                "Amarelo e Branco",
                1955
        );

        System.out.println("\nClasses dos alunos\n");

        Aluno aluno1 = new Aluno(
                "Arthur",
                16,
                "IA26",
                "123420263037",
                "Informatica"
        );
        Aluno aluno2 = new Aluno(
                "Henrique",
                16,
                "AB26",
                "432120263007",
                "Agropecuaria"
        );

        aluno1.exibirDados();
        System.out.println(" ");
        aluno2.exibirDados();
    }

}
